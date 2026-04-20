import { useEffect, useState } from 'react'
import api from '../api/client.js'

function Card({ title, value, tone }) {
  return (
    <div className={`rounded-2xl border p-5 ${tone}`}>
      <p className="text-sm font-medium">{title}</p>
      <p className="mt-2 text-3xl font-bold">{value}</p>
    </div>
  )
}

function DashboardPage() {
  const [stats, setStats] = useState({ totalVendors: 0, pendingApprovals: 0, activeContracts: 0, expiringContracts: 0 })

  useEffect(() => {
    const load = async () => {
      const [vendorsRes, contractsRes] = await Promise.all([
        api.get('/api/vendors?page=0&size=100'),
        api.get('/api/contracts?page=0&size=200'),
      ])
      const vendors = vendorsRes.data.content || []
      const contracts = contractsRes.data.content || []
      setStats({
        totalVendors: vendors.length,
        pendingApprovals: vendors.filter((v) => v.status === 'REGISTERED' || v.status === 'UNDER_REVIEW').length,
        activeContracts: contracts.filter((c) => c.status === 'ACTIVE').length,
        expiringContracts: contracts.filter((c) => c.status === 'EXPIRING').length,
      })
    }
    load().catch(() => {})
  }, [])

  return (
    <div className="space-y-6">
      <h2 className="text-2xl font-bold text-slate-800">Dashboard Overview</h2>
      <div className="grid gap-4 md:grid-cols-2 xl:grid-cols-4">
        <Card title="Total Vendors" value={stats.totalVendors} tone="border-slate-200 bg-white text-slate-700" />
        <Card title="Pending Approvals" value={stats.pendingApprovals} tone="border-amber-200 bg-amber-50 text-amber-800" />
        <Card title="Active Contracts" value={stats.activeContracts} tone="border-emerald-200 bg-emerald-50 text-emerald-800" />
        <Card title="Expiring Contracts" value={stats.expiringContracts} tone="border-rose-200 bg-rose-50 text-rose-800" />
      </div>
    </div>
  )
}

export default DashboardPage
