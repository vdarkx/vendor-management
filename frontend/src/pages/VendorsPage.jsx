import { useEffect, useState } from 'react'
import api from '../api/client.js'
import StatusBadge from '../components/StatusBadge.jsx'

const initial = {
  companyName: '',
  registrationNumber: '',
  panNumber: '',
  gstNumber: '',
  vendorType: 'SMALL_BUSINESS',
  category: '',
  address: '',
  phone: '',
  email: '',
}

function VendorsPage() {
  const [vendors, setVendors] = useState([])
  const [selected, setSelected] = useState(null)
  const [form, setForm] = useState(initial)

  const loadVendors = async () => {
    const { data } = await api.get('/api/vendors?page=0&size=100&sortBy=id&direction=desc')
    setVendors(data.content || [])
  }

  useEffect(() => {
    loadVendors().catch(() => {})
  }, [])

  const submit = async (e) => {
    e.preventDefault()
    await api.post('/api/vendors/register', form)
    setForm(initial)
    loadVendors()
  }

  return (
    <div className="grid gap-6 xl:grid-cols-3">
      <section className="rounded-2xl border border-slate-200 bg-white p-5 xl:col-span-2">
        <h3 className="mb-4 text-lg font-semibold">Vendor List</h3>
        <div className="overflow-x-auto">
          <table className="min-w-full text-sm">
            <thead>
              <tr className="border-b text-left text-slate-500">
                <th className="px-2 py-3">Company</th>
                <th className="px-2 py-3">Email</th>
                <th className="px-2 py-3">Type</th>
                <th className="px-2 py-3">Status</th>
              </tr>
            </thead>
            <tbody>
              {vendors.map((v) => (
                <tr key={v.id} className="cursor-pointer border-b hover:bg-slate-50" onClick={() => setSelected(v)}>
                  <td className="px-2 py-3">{v.companyName}</td>
                  <td className="px-2 py-3">{v.email}</td>
                  <td className="px-2 py-3">{v.vendorType}</td>
                  <td className="px-2 py-3"><StatusBadge value={v.status} /></td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </section>

      <section className="space-y-6">
        <form onSubmit={submit} className="rounded-2xl border border-slate-200 bg-white p-5">
          <h3 className="mb-4 text-lg font-semibold">Register Vendor</h3>
          <div className="space-y-3">
            {Object.keys(initial).map((k) =>
              k === 'vendorType' ? (
                <select key={k} value={form[k]} onChange={(e) => setForm({ ...form, [k]: e.target.value })} className="w-full rounded-lg border px-3 py-2">
                  <option value="INDIVIDUAL">INDIVIDUAL</option>
                  <option value="SMALL_BUSINESS">SMALL_BUSINESS</option>
                  <option value="LARGE_ENTERPRISE">LARGE_ENTERPRISE</option>
                </select>
              ) : (
                <input key={k} value={form[k]} onChange={(e) => setForm({ ...form, [k]: e.target.value })} placeholder={k} className="w-full rounded-lg border px-3 py-2" required />
              )
            )}
          </div>
          <button className="mt-4 w-full rounded-lg bg-blue-600 py-2 text-white">Save Vendor</button>
        </form>

        <div className="rounded-2xl border border-slate-200 bg-white p-5">
          <h3 className="mb-3 text-lg font-semibold">Vendor Details</h3>
          {!selected ? <p className="text-sm text-slate-500">Select a vendor from the list.</p> : (
            <div className="space-y-2 text-sm">
              <p><b>Name:</b> {selected.companyName}</p>
              <p><b>PAN:</b> {selected.panNumber}</p>
              <p><b>GST:</b> {selected.gstNumber}</p>
              <p><b>Status:</b> <StatusBadge value={selected.status} /></p>
            </div>
          )}
        </div>
      </section>
    </div>
  )
}

export default VendorsPage
