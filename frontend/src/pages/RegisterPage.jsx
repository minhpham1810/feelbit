import { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';

export default function RegisterPage() {
  const { register } = useAuth();
  const navigate = useNavigate();
  const [form, setForm] = useState({ username: '', email: '', password: '', confirm: '' });
  const [error, setError] = useState(null);
  const [busy, setBusy] = useState(false);

  const set = (field) => (e) => setForm((f) => ({ ...f, [field]: e.target.value }));

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (form.password !== form.confirm) {
      setError('Passwords do not match');
      return;
    }
    setBusy(true);
    setError(null);
    try {
      await register(form.username, form.email, form.password);
      navigate('/', { replace: true });
    } catch (err) {
      setError(err.message);
    } finally {
      setBusy(false);
    }
  };

  return (
    <div className="flex min-h-screen items-center justify-center">
      <div className="w-full max-w-sm rounded-2xl bg-white p-8 shadow-sm">
        <h1 className="mb-1 text-center text-2xl font-bold text-[#223843]">
          Create your account
        </h1>
        <p className="mb-6 text-center text-sm text-[#223843]/60">
          Start tracking how you feel
        </p>
        <form onSubmit={handleSubmit} className="flex flex-col gap-4">
          <input
            className="rounded-lg border border-[#93E1D8] px-3 py-2 text-[#223843] outline-none focus:border-[#5fbfb2]"
            placeholder="Username (3–30 chars)"
            value={form.username}
            onChange={set('username')}
            required
            minLength={3}
            maxLength={30}
            autoComplete="username"
          />
          <input
            className="rounded-lg border border-[#93E1D8] px-3 py-2 text-[#223843] outline-none focus:border-[#5fbfb2]"
            type="email"
            placeholder="Email"
            value={form.email}
            onChange={set('email')}
            required
            autoComplete="email"
          />
          <input
            className="rounded-lg border border-[#93E1D8] px-3 py-2 text-[#223843] outline-none focus:border-[#5fbfb2]"
            type="password"
            placeholder="Password (min 8 chars)"
            value={form.password}
            onChange={set('password')}
            required
            minLength={8}
            autoComplete="new-password"
          />
          <input
            className="rounded-lg border border-[#93E1D8] px-3 py-2 text-[#223843] outline-none focus:border-[#5fbfb2]"
            type="password"
            placeholder="Confirm password"
            value={form.confirm}
            onChange={set('confirm')}
            required
            autoComplete="new-password"
          />
          {error && <p className="text-sm text-red-600">{error}</p>}
          <button
            type="submit"
            disabled={busy}
            className="rounded-full bg-[#93E1D8] py-2.5 font-semibold text-[#223843] transition hover:bg-[#7ed6cb] disabled:opacity-50"
          >
            {busy ? 'Creating account…' : 'Create account'}
          </button>
        </form>
        <p className="mt-4 text-center text-sm text-[#223843]/60">
          Already have an account?{' '}
          <Link to="/login" className="font-medium text-[#2b8a7e] hover:underline">
            Sign in
          </Link>
        </p>
      </div>
    </div>
  );
}
