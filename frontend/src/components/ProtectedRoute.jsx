import { Navigate, Outlet } from 'react-router-dom';
import { useAuth } from '../context/AuthContext.jsx';

export default function ProtectedRoute() {
  const { isAuthenticated, restoring } = useAuth();

  if (restoring) {
    return (
      <div className="flex h-screen items-center justify-center text-[#223843]/50">
        Restoring session…
      </div>
    );
  }
  return isAuthenticated ? <Outlet /> : <Navigate to="/login" replace />;
}
