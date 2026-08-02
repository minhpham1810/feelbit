import { useEffect, useMemo, useState } from 'react';
import BackButton from '../components/BackButton.jsx';
import { moodApi } from '../lib/api.js';
import { emotionForScore } from '../components/EmotionPicker.jsx';

/**
 * Mirrors Journal History.fxml — a ComboBox to pick a past
 * entry, then a read-only display area for it.
 */
export default function HistoryPage() {
  const [entries, setEntries] = useState(null);
  const [selectedId, setSelectedId] = useState('');
  const [error, setError] = useState(null);

  useEffect(() => {
    moodApi
      .history(0, 100)
      .then((h) => setEntries(h.content ?? []))
      .catch((e) => setError(e.message));
  }, []);

  const selected = useMemo(
    () => (entries ?? []).find((e) => String(e.id) === selectedId) ?? null,
    [entries, selectedId],
  );

  const labelFor = (entry) => {
    const date = new Date(entry.createdAt).toLocaleDateString();
    const snippet = entry.journalText
      ? entry.journalText.slice(0, 40) + (entry.journalText.length > 40 ? '…' : '')
      : 'No journal text';
    return `${date} — ${snippet}`;
  };

  return (
    <div className="mx-auto max-w-lg">
      <BackButton />
      <h1 className="mb-6 text-center text-xl font-semibold text-[#223843]">Journal History</h1>

      {error && <p className="text-center text-sm text-red-600">{error}</p>}
      {!entries && !error && (
        <p className="animate-pulse text-center text-sm text-[#223843]/50">Loading entries…</p>
      )}

      {entries && entries.length === 0 && (
        <p className="text-center text-sm text-[#223843]/50">
          No entries yet — log a mood to start your journal.
        </p>
      )}

      {entries && entries.length > 0 && (
        <div className="space-y-4">
          <select
            value={selectedId}
            onChange={(e) => setSelectedId(e.target.value)}
            className="w-full rounded-lg border border-[#93E1D8] bg-white px-3 py-2 text-sm text-[#223843] outline-none focus:border-[#5fbfb2]"
          >
            <option value="">Select an entry…</option>
            {entries.map((entry) => (
              <option key={entry.id} value={entry.id}>
                {labelFor(entry)}
              </option>
            ))}
          </select>

          {selected ? (
            <div className="rounded-2xl bg-white p-6 shadow-sm">
              <div className="mb-3 flex items-center gap-2">
                <span className="text-2xl">{emotionForScore(selected.emojiScore).emoji}</span>
                <span className="text-xs text-[#223843]/50">
                  {new Date(selected.createdAt).toLocaleString()}
                </span>
              </div>
              <p className="whitespace-pre-wrap text-sm leading-relaxed text-[#223843]">
                {selected.journalText || 'No journal text'}
              </p>
              {selected.triggers?.length > 0 && (
                <p className="mt-3 text-xs text-[#223843]/50">
                  Trigger: {selected.triggers.join(', ')}
                </p>
              )}
            </div>
          ) : (
            <p className="pt-6 text-center text-sm text-[#223843]/40">
              Choose an entry above to read it.
            </p>
          )}
        </div>
      )}
    </div>
  );
}
