import { useState } from 'react'
import api from '../api/client.js'
import StatusBadge from '../components/StatusBadge.jsx'

const stageOrder = ['PROCUREMENT_REVIEW', 'LEGAL_REVIEW', 'FINANCE_REVIEW', 'COMPLETED']

function WorkflowPage() {
  const [form, setForm] = useState({ workflowId: '', assignedUserId: '', remarks: '' })
  const [workflow, setWorkflow] = useState(null)

  const act = async (action) => {
    const { data } = await api.put(`/api/onboarding-workflow/${form.workflowId}/${action}`, {
      assignedUserId: Number(form.assignedUserId),
      remarks: form.remarks,
    })
    setWorkflow(data)
  }

  const currentIndex = workflow ? stageOrder.indexOf(workflow.currentStage) : -1

  return (
    <div className="space-y-6">
      <section className="rounded-2xl border border-slate-200 bg-white p-5">
        <h3 className="mb-4 text-lg font-semibold">Onboarding Workflow</h3>
        <div className="grid gap-3 md:grid-cols-3">
          <input className="rounded-lg border px-3 py-2" placeholder="Workflow ID" value={form.workflowId} onChange={(e) => setForm({ ...form, workflowId: e.target.value })} />
          <input className="rounded-lg border px-3 py-2" placeholder="Approver User ID" value={form.assignedUserId} onChange={(e) => setForm({ ...form, assignedUserId: e.target.value })} />
          <input className="rounded-lg border px-3 py-2" placeholder="Remarks" value={form.remarks} onChange={(e) => setForm({ ...form, remarks: e.target.value })} />
        </div>
        <div className="mt-4 flex gap-3">
          <button onClick={() => act('approve')} className="rounded-lg bg-emerald-600 px-4 py-2 text-white">Approve</button>
          <button onClick={() => act('reject')} className="rounded-lg bg-rose-600 px-4 py-2 text-white">Reject</button>
        </div>
      </section>

      <section className="rounded-2xl border border-slate-200 bg-white p-5">
        <h4 className="mb-4 font-semibold">Stage Progress</h4>
        <div className="grid gap-3 md:grid-cols-4">
          {stageOrder.map((stage, idx) => (
            <div key={stage} className={`rounded-xl border p-4 ${idx <= currentIndex ? 'border-emerald-200 bg-emerald-50' : 'border-slate-200 bg-slate-50'}`}>
              <p className="text-xs text-slate-500">Stage {idx + 1}</p>
              <p className="text-sm font-medium">{stage.replace('_REVIEW', '').replace('_', ' ')}</p>
            </div>
          ))}
        </div>
        {workflow ? (
          <div className="mt-4 flex items-center justify-between rounded-lg border p-4">
            <p className="text-sm">Current Stage: <b>{workflow.currentStage}</b></p>
            <StatusBadge value={workflow.stageStatus} />
          </div>
        ) : null}
      </section>
    </div>
  )
}

export default WorkflowPage
