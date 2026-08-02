import { Routes, Route, Navigate } from 'react-router-dom';
import LoginPage from './pages/LoginPage.jsx';
import RegisterPage from './pages/RegisterPage.jsx';
import HomePage from './pages/HomePage.jsx';
import LogEmotionPage from './pages/LogEmotionPage.jsx';
import MoodStatsPage from './pages/MoodStatsPage.jsx';
import SuggestionPage from './pages/SuggestionPage.jsx';
import HistoryPage from './pages/HistoryPage.jsx';
import ProtectedRoute from './components/ProtectedRoute.jsx';
import Layout from './components/Layout.jsx';

export default function App() {
  return (
    <Routes>
      <Route path="/login" element={<LoginPage />} />
      <Route path="/register" element={<RegisterPage />} />

      <Route element={<ProtectedRoute />}>
        <Route element={<Layout />}>
          <Route path="/" element={<HomePage />} />
          <Route path="/log" element={<LogEmotionPage />} />
          <Route path="/stats" element={<MoodStatsPage />} />
          <Route path="/suggestion/:entryId" element={<SuggestionPage />} />
          <Route path="/history" element={<HistoryPage />} />
        </Route>
      </Route>

      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
}
