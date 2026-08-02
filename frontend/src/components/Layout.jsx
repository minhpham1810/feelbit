import { Outlet, useLocation, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';

/**
 * Minimal shell — the original app's navigation lives on the
 * main interface screen itself (big action buttons), not a
 * persistent nav bar.
 */
export default function Layout() {
  const { logout } = useAuth();
  const navigate = useNavigate();
  const location = useLocation();

  const handleLogout = async () => {
    await logout();
    navigate('/login', { replace: true });
  };

  return (
    <div className="flex min-h-screen flex-col">
      {location.pathname !== '/' && (
        <header className="flex items-center justify-between bg-[#93E1D8] px-6 py-3">
          <button
            onClick={() => navigate('/')}
            className="text-lg font-bold tracking-tight text-[#223843]"
          >
            FeelBit
          </button>
          <button
            onClick={handleLogout}
            className="rounded-full px-3 py-1.5 text-sm text-[#223843]/80 transition hover:bg-white/40"
          >
            Logout
          </button>
        </header>
      )}
      <main className="flex-1 px-6 py-8">
        <Outlet />
      </main>
    </div>
  );
}
