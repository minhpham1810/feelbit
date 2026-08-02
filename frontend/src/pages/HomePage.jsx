import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';

/**
 * Mirrors MainInterface.fxml — a centered home hub with the
 * logo and large action buttons, plus logout.
 */
export default function HomePage() {
  const { username, logout } = useAuth();
  const navigate = useNavigate();

  const actions = [
    { to: '/log', label: 'Log Mood', hint: 'How are you feeling today?' },
    { to: '/stats', label: 'Mood Stats', hint: 'See your emotion trends' },
    { to: '/history', label: 'Journal Entries', hint: 'Revisit past check-ins' },
  ];

  const handleLogout = async () => {
    await logout();
    navigate('/login', { replace: true });
  };

  return (
    <div className="mx-auto flex max-w-md flex-col items-center pt-10">
      <h1 className="text-4xl font-bold tracking-tight text-[#223843]">FeelBit</h1>
      {username && (
        <p className="mt-2 text-sm text-[#223843]/60">Welcome back, {username}</p>
      )}

      <div className="mt-12 flex w-full flex-col gap-4">
        {actions.map(({ to, label, hint }) => (
          <button
            key={to}
            onClick={() => navigate(to)}
            className="group w-full rounded-2xl bg-[#93E1D8] px-6 py-5 text-left shadow-sm transition hover:bg-[#7ed6cb] active:scale-[0.99]"
          >
            <span className="block text-lg font-semibold text-[#223843]">{label}</span>
            <span className="block text-sm text-[#223843]/60">{hint}</span>
          </button>
        ))}

        <button
          onClick={handleLogout}
          className="mt-4 w-full rounded-2xl border border-[#223843]/20 px-6 py-3 text-sm text-[#223843]/70 transition hover:bg-white/60"
        >
          Logout
        </button>
      </div>
    </div>
  );
}
