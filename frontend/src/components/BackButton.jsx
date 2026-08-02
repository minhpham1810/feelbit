import { useNavigate } from 'react-router-dom';

/**
 * Every sub-screen in the original app has a back button
 * returning to the main interface.
 */
export default function BackButton({ to = '/' }) {
  const navigate = useNavigate();
  return (
    <button
      type="button"
      onClick={() => navigate(to)}
      className="mb-6 inline-flex items-center gap-1 rounded-full px-3 py-1.5 text-sm text-[#223843]/70 transition hover:bg-[#93E1D8]/30"
    >
      ← Back to home
    </button>
  );
}
