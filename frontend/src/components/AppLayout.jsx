import { Bell, FileText, Gauge, GitBranch, LayoutDashboard, LogOut, Users } from 'lucide-react'
import { NavLink, Outlet } from 'react-router-dom'
import { useAuth } from '../state/AuthContext.jsx'

const navItems = [
  { to: '/dashboard', label: 'Dashboard', icon: LayoutDashboard },
  { to: '/vendors', label: 'Vendors', icon: Users },
  { to: '/documents', label: 'Documents', icon: FileText },
  { to: '/workflow', label: 'Workflow', icon: GitBranch },
  { to: '/contracts', label: 'Contracts', icon: Bell },
  { to: '/performance', label: 'Performance', icon: Gauge },
]

function AppLayout() {
  const { user, logout } = useAuth()

  return (
    <div className="flex min-h-screen bg-slate-50">
      <aside className="hidden w-72 flex-col border-r border-slate-200 bg-white p-5 lg:flex">
        <h1 className="mb-8 text-xl font-bold text-slate-800">Vendor CLM</h1>
        <nav className="space-y-2">
          {navItems.map((item) => (
            <NavLink
              key={item.to}
              to={item.to}
              className={({ isActive }) =>
                `flex items-center gap-3 rounded-xl px-4 py-3 text-sm font-medium ${
                  isActive ? 'bg-blue-50 text-blue-700' : 'text-slate-600 hover:bg-slate-100'
                }`
              }
            >
              <item.icon size={18} />
              {item.label}
            </NavLink>
          ))}
        </nav>
      </aside>

      <div className="flex-1">
        <header className="flex items-center justify-between border-b border-slate-200 bg-white px-5 py-4">
          <div>
            <p className="text-sm text-slate-500">Vendor Onboarding & Contract Lifecycle</p>
            <p className="text-base font-semibold text-slate-800">{user?.role}</p>
          </div>
          <button
            onClick={logout}
            className="inline-flex items-center gap-2 rounded-lg bg-slate-900 px-4 py-2 text-sm font-medium text-white"
          >
            <LogOut size={16} />
            Logout
          </button>
        </header>
        <main className="p-5 md:p-7">
          <Outlet />
        </main>
      </div>
    </div>
  )
}

export default AppLayout
