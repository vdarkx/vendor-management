const statusStyles = {
  APPROVED: 'bg-emerald-100 text-emerald-700',
  ACTIVE: 'bg-emerald-100 text-emerald-700',
  VERIFIED: 'bg-emerald-100 text-emerald-700',
  COMPLETED: 'bg-emerald-100 text-emerald-700',
  PENDING: 'bg-amber-100 text-amber-700',
  PENDING_APPROVAL: 'bg-amber-100 text-amber-700',
  REGISTERED: 'bg-amber-100 text-amber-700',
  UNDER_REVIEW: 'bg-amber-100 text-amber-700',
  EXPIRING: 'bg-amber-100 text-amber-700',
  REJECTED: 'bg-rose-100 text-rose-700',
  BLACKLISTED: 'bg-rose-100 text-rose-700',
  EXPIRED: 'bg-rose-100 text-rose-700',
  TERMINATED: 'bg-rose-100 text-rose-700',
  DRAFT: 'bg-slate-100 text-slate-700',
}

function StatusBadge({ value }) {
  if (!value) return null
  return (
    <span className={`rounded-full px-3 py-1 text-xs font-semibold ${statusStyles[value] || 'bg-slate-100 text-slate-700'}`}>
      {value}
    </span>
  )
}

export default StatusBadge
