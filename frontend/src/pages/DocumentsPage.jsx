import { useState } from 'react'
import api from '../api/client.js'
import StatusBadge from '../components/StatusBadge.jsx'

function DocumentsPage() {
  const [upload, setUpload] = useState({ vendorId: '', documentType: 'GST', documentUrl: '', fileSizeBytes: 0 })
  const [verify, setVerify] = useState({ documentId: '', verifiedById: '', status: 'VERIFIED' })
  const [logs, setLogs] = useState([])

  const uploadDocument = async (e) => {
    e.preventDefault()
    const { data } = await api.post('/api/vendor-documents', { ...upload, vendorId: Number(upload.vendorId) })
    setLogs((p) => [data, ...p])
  }

  const verifyDocument = async (e) => {
    e.preventDefault()
    const { data } = await api.put(`/api/vendor-documents/${verify.documentId}/verify`, {
      verifiedById: Number(verify.verifiedById),
      status: verify.status,
    })
    setLogs((p) => [data, ...p.filter((x) => x.id !== data.id)])
  }

  return (
    <div className="grid gap-6 lg:grid-cols-2">
      <form onSubmit={uploadDocument} className="rounded-2xl border border-slate-200 bg-white p-5">
        <h3 className="mb-4 text-lg font-semibold">Upload Document</h3>
        <div className="space-y-3">
          <input className="w-full rounded-lg border px-3 py-2" placeholder="Vendor ID" value={upload.vendorId} onChange={(e) => setUpload({ ...upload, vendorId: e.target.value })} required />
          <select className="w-full rounded-lg border px-3 py-2" value={upload.documentType} onChange={(e) => setUpload({ ...upload, documentType: e.target.value })}>
            <option>GST</option><option>PAN</option><option>BANK_PROOF</option><option>COMPLIANCE</option>
          </select>
          <input className="w-full rounded-lg border px-3 py-2" placeholder="Document URL" value={upload.documentUrl} onChange={(e) => setUpload({ ...upload, documentUrl: e.target.value })} required />
          <input className="w-full rounded-lg border px-3 py-2" placeholder="File Size Bytes" type="number" value={upload.fileSizeBytes} onChange={(e) => setUpload({ ...upload, fileSizeBytes: Number(e.target.value) })} />
        </div>
        <button className="mt-4 w-full rounded-lg bg-blue-600 py-2 text-white">Upload</button>
      </form>

      <form onSubmit={verifyDocument} className="rounded-2xl border border-slate-200 bg-white p-5">
        <h3 className="mb-4 text-lg font-semibold">Verify Document</h3>
        <div className="space-y-3">
          <input className="w-full rounded-lg border px-3 py-2" placeholder="Document ID" value={verify.documentId} onChange={(e) => setVerify({ ...verify, documentId: e.target.value })} required />
          <input className="w-full rounded-lg border px-3 py-2" placeholder="Verifier User ID" value={verify.verifiedById} onChange={(e) => setVerify({ ...verify, verifiedById: e.target.value })} required />
          <select className="w-full rounded-lg border px-3 py-2" value={verify.status} onChange={(e) => setVerify({ ...verify, status: e.target.value })}>
            <option>VERIFIED</option><option>REJECTED</option>
          </select>
        </div>
        <button className="mt-4 w-full rounded-lg bg-slate-900 py-2 text-white">Update Verification</button>
      </form>

      <section className="rounded-2xl border border-slate-200 bg-white p-5 lg:col-span-2">
        <h3 className="mb-4 text-lg font-semibold">Recent Document Actions</h3>
        <div className="space-y-3">
          {logs.map((d) => (
            <div key={d.id} className="flex items-center justify-between rounded-lg border p-3">
              <div>
                <p className="font-medium">Doc #{d.id} - {d.documentType}</p>
                <p className="text-xs text-slate-500">Vendor ID: {d.vendorId}</p>
              </div>
              <StatusBadge value={d.verificationStatus} />
            </div>
          ))}
        </div>
      </section>
    </div>
  )
}

export default DocumentsPage
