const API_BASE_URL = (import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:8080').replace(/\/$/, '');

const STORAGE_KEY = 'feelbit.auth';
let refreshPromise = null;

function getSession() {
  try {
    const value = localStorage.getItem(STORAGE_KEY);
    return value ? JSON.parse(value) : null;
  } catch {
    return null;
  }
}

function saveSession(session) {
  localStorage.setItem(STORAGE_KEY, JSON.stringify(session));
}

export function clearSession() {
  localStorage.removeItem(STORAGE_KEY);
}

function messageFrom(response, body) {
  if (body && typeof body === 'object') {
    return body.message ?? body.error ?? body.detail ?? `Request failed (${response.status})`;
  }
  return body || `Request failed (${response.status})`;
}

async function request(path, { method = 'GET', body, token, retryOnUnauthorized = true } = {}) {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    method,
    headers: {
      Accept: 'application/json',
      ...(body !== undefined ? { 'Content-Type': 'application/json' } : {}),
      ...(token ? { Authorization: `Bearer ${token}` } : {}),
    },
    ...(body !== undefined ? { body: JSON.stringify(body) } : {}),
  });

  if (response.status === 401 && retryOnUnauthorized && getSession()?.refreshToken) {
    const session = await refreshSession();
    return request(path, { method, body, token: session.accessToken, retryOnUnauthorized: false });
  }

  if (response.status === 204) return null;

  const text = await response.text();
  let data = null;
  try {
    data = text ? JSON.parse(text) : null;
  } catch {
    data = text;
  }

  if (!response.ok) throw new Error(messageFrom(response, data));
  return data;
}

async function refreshSession() {
  if (refreshPromise) return refreshPromise;

  const refreshToken = getSession()?.refreshToken;
  if (!refreshToken) throw new Error('Your session has expired. Please sign in again.');

  refreshPromise = request('/api/auth/refresh', {
    method: 'POST',
    body: { refreshToken },
    retryOnUnauthorized: false,
  })
    .then((session) => {
      saveSession(session);
      return session;
    })
    .catch((error) => {
      clearSession();
      throw error;
    })
    .finally(() => {
      refreshPromise = null;
    });

  return refreshPromise;
}

export const authApi = {
  async login(username, password) {
    const session = await request('/api/auth/login', { method: 'POST', body: { username, password } });
    saveSession(session);
    return session;
  },

  async register(username, email, password) {
    const session = await request('/api/auth/register', {
      method: 'POST',
      body: { username, email, password },
    });
    saveSession(session);
    return session;
  },

  async restore() {
    if (!getSession()?.refreshToken) return null;
    return refreshSession();
  },

  async logout() {
    const token = getSession()?.accessToken;
    try {
      if (token) await request('/api/auth/logout', { method: 'POST', token, retryOnUnauthorized: false });
    } finally {
      clearSession();
    }
  },
};

function authenticatedRequest(path, options) {
  return request(path, { ...options, token: getSession()?.accessToken });
}

export const moodApi = {
  create(emojiScore, triggers, journalText) {
    return authenticatedRequest('/api/moods', { method: 'POST', body: { emojiScore, triggers, journalText } });
  },
  history(page = 0, size = 20) {
    return authenticatedRequest(`/api/moods?page=${page}&size=${size}`);
  },
  stats() {
    return authenticatedRequest('/api/moods/stats');
  },
};

export const suggestionApi = {
  forEntry(entryId) {
    return authenticatedRequest(`/api/suggestions/mood/${entryId}`, { method: 'POST' });
  },
};
