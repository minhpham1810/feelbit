import { createContext, useContext, useEffect, useMemo, useState } from 'react';
import { authApi, clearSession } from '../lib/api.js';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [session, setSession] = useState(null);
  const [restoring, setRestoring] = useState(true);

  useEffect(() => {
    let active = true;

    authApi
      .restore()
      .then((restoredSession) => {
        if (active) setSession(restoredSession);
      })
      .catch(() => {
        clearSession();
        if (active) setSession(null);
      })
      .finally(() => {
        if (active) setRestoring(false);
      });

    return () => {
      active = false;
    };
  }, []);

  const value = useMemo(() => ({
    username: session?.username ?? null,
    isAuthenticated: Boolean(session?.accessToken),
    restoring,
    async login(username, password) {
      const nextSession = await authApi.login(username, password);
      setSession(nextSession);
    },
    async register(username, email, password) {
      const nextSession = await authApi.register(username, email, password);
      setSession(nextSession);
    },
    async logout() {
      await authApi.logout();
      setSession(null);
    },
  }), [session, restoring]);

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (!context) throw new Error('useAuth must be used inside an AuthProvider');
  return context;
}
