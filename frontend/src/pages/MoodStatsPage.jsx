import { useEffect, useState } from 'react';
import { Pie } from 'react-chartjs-2';
import { Chart as ChartJS, ArcElement, Tooltip, Legend } from 'chart.js';
import BackButton from '../components/BackButton.jsx';
import { moodApi } from '../lib/api.js';

ChartJS.register(ArcElement, Tooltip, Legend);

const SLICES = [
  { score: 5, label: '😄 Great',    color: '#34d399' },
  { score: 4, label: '🙂 Good',     color: '#86efac' },
  { score: 3, label: '😐 Okay',     color: '#fde68a' },
  { score: 2, label: '😕 Low',      color: '#fdba74' },
  { score: 1, label: '😢 Rough',    color: '#fca5a5' },
];

/**
 * Mirrors MoodStats.fxml — teal "Mood Pie Charts" title bar,
 * a PieChart of mood distribution, and a back button.
 */
export default function MoodStatsPage() {
  const [stats, setStats] = useState(null);
  const [error, setError] = useState(null);

  useEffect(() => {
    moodApi.stats().then(setStats).catch((e) => setError(e.message));
  }, []);

  const chartData = stats && {
    labels: SLICES.map((s) => s.label),
    datasets: [
      {
        data: SLICES.map((s) => stats.scoreDistribution?.[s.score] ?? 0),
        backgroundColor: SLICES.map((s) => s.color),
        borderColor: '#EBFFFD',
        borderWidth: 2,
      },
    ],
  };

  return (
    <div className="mx-auto max-w-lg">
      <BackButton />
      <div className="overflow-hidden rounded-2xl bg-white shadow-sm">
        <h1 className="bg-[#93E1D8] py-3 text-center text-lg font-semibold text-[#223843]">
          Mood Pie Charts
        </h1>
        <div className="p-8">
          {error && <p className="text-center text-sm text-red-600">{error}</p>}
          {!stats && !error && (
            <p className="animate-pulse text-center text-sm text-[#223843]/50">Loading stats…</p>
          )}
          {stats && (
            stats.totalEntries === 0 ? (
              <p className="text-center text-sm text-[#223843]/50">
                No check-ins yet — log your first mood to see stats.
              </p>
            ) : (
              <>
                <Pie
                  data={chartData}
                  options={{
                    responsive: true,
                    plugins: { legend: { position: 'bottom' } },
                  }}
                />
                <p className="mt-6 text-center text-sm text-[#223843]/60">
                  {stats.totalEntries} total check-ins
                </p>
              </>
            )
          )}
        </div>
      </div>
    </div>
  );
}
