import { useEffect, useState } from 'react'
import api from '../api/client.js'
import StatusBadge from '../components/StatusBadge.jsx'

const blank = {
  vendorId: '',
  contractNumber: '',
  contractType: '',
  startDate: '',
  endDate: '',
  renewalType: 'AUTO',
  value: '',
}

function ContractsPage() {
  const [contracts, setContracts] = useState([])
  const [form, setForm] = useState(blank)
  const [actions, setActions] = useState({ id: '', approvedById: '', approvalLevel: 1, remarks: '', newEndDate: '' })

  const load = async () => {
    const { data } = await api.get('/api/contracts?page=0&size=200')
    setContracts(data.content || [])
  }

  useEffect(() => {
    load().catch(() => {})
  }, [])

  const createContract = async (e) => {
    e.preventDefault()
    await api.post('/api/contracts', { ...form, vendorId: Number(form.vendorId), value: Number(form.value) })
    setForm(blank)
    load()
  }

  const approve = async () => {
    await api.put(`/api/contracts/${actions.id}/approve`, {
      approvedById: Number(actions.approvedById),
      approvalLevel: Number(actions.approvalLevel),
      remarks: actions.remarks,
    })
    load()
  }
  const activate = async () => { await api.put(`/api/contracts/${actions.id}/activate`); load() }
  const renew = async () => { await api.put(`/api/contracts/${actions.id}/renew`, { newEndDate: actions.newEndDate }); load() }
  const terminate = async () => { await api.put(`/api/contracts/${actions.id}/terminate`); load() }

  return (
    <div className="space-y-6">
      <section className="rounded-2xl border border-slate-200 bg-white p-5">
        <h3 className="mb-4 text-lg font-semibold">Create Contract</h3>
        <form onSubmit={createContract} className="grid gap-3 md:grid-cols-4">
          {Object.keys(blank).map((k) =>
            k === 'renewalType' ? (
              <select key={k} className="rounded-lg border px-3 py-2" value={form[k]} onChange={(e) => setForm({ ...form, [k]: e.target.value })}>
                <option value="AUTO">AUTO</option><option value="MANUAL">MANUAL</option>
              </select>
            ) : (
              <input key={k} className="rounded-lg border px-3 py-2" type={k.includes('Date') ? 'date' : 'text'} placeholder={k} value={form[k]} onChange={(e) => setForm({ ...form, [k]: e.target.value })} required />
            )
          )}
          <button className="rounded-lg bg-blue-600 px-4 py-2 text-white">Save Contract</button>
        </form>
      </section>

      <section className="rounded-2xl border border-slate-200 bg-white p-5">
        <h3 className="mb-4 text-lg font-semibold">Approve / Activate / Renew / Terminate</h3>
        <div className="grid gap-3 md:grid-cols-5">
          <input className="rounded-lg border px-3 py-2" placeholder="Contract ID" value={actions.id} onChange={(e) => setActions({ ...actions, id: e.target.value })} />
          <input className="rounded-lg border px-3 py-2" placeholder="Approved By ID" value={actions.approvedById} onChange={(e) => setActions({ ...actions, approvedById: e.target.value })} />
          <input className="rounded-lg border px-3 py-2" placeholder="Approval Level" value={actions.approvalLevel} onChange={(e) => setActions({ ...actions, approvalLevel: e.target.value })} />
          <input className="rounded-lg border px-3 py-2" placeholder="Renew Date" type="date" value={actions.newEndDate} onChange={(e) => setActions({ ...actions, newEndDate: e.target.value })} />
          <input className="rounded-lg border px-3 py-2" placeholder="Remarks" value={actions.remarks} onChange={(e) => setActions({ ...actions, remarks: e.target.value })} />
        </div>
        <div className="mt-4 flex flex-wrap gap-2">
          <button onClick={approve} className="rounded-lg bg-amber-500 px-3 py-2 text-white">Approve</button>
          <button onClick={activate} className="rounded-lg bg-emerald-600 px-3 py-2 text-white">Activate</button>
          <button onClick={renew} className="rounded-lg bg-blue-600 px-3 py-2 text-white">Renew</button>
          <button onClick={terminate} className="rounded-lg bg-rose-600 px-3 py-2 text-white">Terminate</button>
        </div>
      </section>

      <section className="rounded-2xl border border-slate-200 bg-white p-5">
        <h3 className="mb-4 text-lg font-semibold">Contracts</h3>
        <div className="overflow-x-auto">
          <table className="min-w-full text-sm">
            <thead><tr className="border-b text-left text-slate-500"><th className="px-2 py-3">Number</th><th className="px-2 py-3">Vendor</th><th className="px-2 py-3">Value</th><th className="px-2 py-3">Status</th></tr></thead>
            <tbody>
              {contracts.map((c) => (
                <tr key={c.id} className="border-b">
                  <td className="px-2 py-3">{c.contractNumber}</td>
                  <td className="px-2 py-3">{c.vendorId}</td>
                  <td className="px-2 py-3">{c.value}</td>
                  <td className="px-2 py-3"><StatusBadge value={c.status} /></td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </section>
    </div>
  )
}

export default ContractsPage
