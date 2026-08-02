import { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import BackButton from '../components/BackButton.jsx';
import { moodApi, suggestionApi } from '../lib/api.js';
import { emotionForScore } from '../components/EmotionPicker.jsx';

/**
 * Mirrors MoodSuggestionHub.fxml — shows the user's journal
 * entry (read-only) above the generated suggestion, with a
 * back-to-home button.
 */
export default function SuggestionPage() {
  const { entryId } = useParams();
  const [entry, setEntry] = useState(null);
  const [suggestion, setSuggestion] = useState(null);
  const [error, setError] = useState(null);

  useEffect(() => {
    // Fetch the suggestion; pull the entry itself from recent history
    suggestionApi
      .forEntry(entryId)
      .then((s) => setSuggestion(s.content))
      .catch((e) => setError(e.message));

    moodApi
      .history(0, 50)
      .then((h) => {
        const found = (h.content ?? []).find((x) => String(x.id) === String(entryId));
        if (found) setEntry(found);
      })
      .catch(() => { /* entry display is best-effort */ });
  }, [entryId]);

  return (
    <div className="mx-auto max-w-lg">
      <BackButton />
      <div className="space-y-6">
        {entry && (
          <section className="rounded-2xl bg-white p-6 shadow-sm">
            <div className="mb-3 flex items-center gap-2">
              <span className="text-2xl">{emotionForScore(entry.emojiScore).emoji}</span>
              <span className="text-xs text-[#223843]/50">
                {new Date(entry.createdAt).toLocaleString()}
              </span>
            </div>
            <p className="whitespace-pre-wrap text-sm leading-relaxed text-[#223843]">
              {entry.journalText || 'No journal text'}
            </p>
            {entry.triggers?.length > 0 && (
              <p className="mt-3 text-xs text-[#223843]/50">
                Trigger: {entry.triggers.join(', ')}
              </p>
            )}
          </section>
        )}

        <section className="rounded-2xl bg-[#93E1D8]/50 p-8">
          <h2 className="mb-4 text-center text-sm font-bold uppercase tracking-wide text-[#223843]/70">
            A thought for you
          </h2>
          {error ? (
            <p className="text-center text-sm text-red-600">{error}</p>
          ) : suggestion ? (
            <p className="text-center text-lg leading-relaxed text-[#223843]">{suggestion}</p>
          ) : (
            <p className="animate-pulse text-center text-sm text-[#223843]/50">
              Generating a suggestion…
            </p>
          )}
        </section>
      </div>
    </div>
  );
}
