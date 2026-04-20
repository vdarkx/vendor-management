import { useState } from 'react'
import api from '../api/client.js'
import StatusBadge from '../components/StatusBadge.jsx'

function PerformancePage() {
  const [form, setForm] = useState({ vendorId: '', evaluatedById: '', metric: '', score: 5 })
  const [items, setItems] = useState([])

  const submit = async (e) => {
    e.preventDefault()
    const { data } = await api.post('/api/vendor-performance', {
      vendorId: Number(form.vendorId),
      evaluatedById: Number(form.evaluatedById),
      metric: form.metric,
      score: Number(form.score),
    })
    setItems((p) => [data, ...p])
    setForm({ vendorId: '', evaluatedById: '', metric: '', score: 5 })
  }

  return (
    <div className="grid gap-6 lg:grid-cols-2">
      <form onSubmit={submit} className="rounded-2xl border border-slate-200 bg-white p-5">
        <h3 className="mb-4 text-lg font-semibold">Add Performance Score</h3>
        <div className="space-y-3">
          <input className="w-full rounded-lg border px-3 py-2" placeholder="Vendor ID" value={form.vendorId} onChange={(e) => setForm({ ...form, vendorId: e.target.value })} required />
          <input className="w-full rounded-lg border px-3 py-2" placeholder="Evaluator User ID" value={form.evaluatedById} onChange={(e) => setForm({ ...form, evaluatedById: e.target.value })} required />
          <input className="w-full rounded-lg border px-3 py-2" placeholder="Metric" value={form.metric} onChange={(e) => setForm({ ...form, metric: e.target.value })} required />
          <input className="w-full rounded-lg border px-3 py-2" type="number" min="1" max="10" value={form.score} onChange={(e) => setForm({ ...form, score: e.target.value })} required />
        </div>
        <button className="mt-4 w-full rounded-lg bg-blue-600 py-2 text-white">Submit Score</button>
      </form>

      <section className="rounded-2xl border border-slate-200 bg-white p-5">
        <h3 className="mb-4 text-lg font-semibold">Low-rated Vendors (Score &lt; 5)</h3>
        <div className="space-y-3">
          {items.filter((i) => i.reviewRequired).map((i) => (
            <div key={i.id} className="flex items-center justify-between rounded-lg border p-3">
              <div>
                <p className="font-medium">Vendor #{i.vendorId}</p>
                <p className="text-xs text-slate-500">{i.metric} - Score {i.score}</p>
              </div>
              <StatusBadge value="REJECTED" />
            </div>
          ))}
        </div>
      </section>
    </div>
  )
}

export default PerformancePage
