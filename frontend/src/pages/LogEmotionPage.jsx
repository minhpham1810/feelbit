import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import BackButton from '../components/BackButton.jsx';
import EmotionPicker, { EMOTIONS } from '../components/EmotionPicker.jsx';
import TriggerSelect from '../components/TriggerSelect.jsx';
import { moodApi } from '../lib/api.js';

/**
 * Mirrors LogEmotion.fxml — one screen:
 * "Select today's Emoji" (toggle group) → "Select trigger"
 * (ComboBox) → journal TextArea → submit.
 */
export default function LogEmotionPage() {
  const navigate = useNavigate();
  const [emotion, setEmotion] = useState(null);
  const [trigger, setTrigger] = useState(null);
  const [journal, setJournal] = useState('');
  const [error, setError] = useState(null);
  const [busy, setBusy] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!emotion) {
      setError('Please select an emotion');
      return;
    }
    setBusy(true);
    setError(null);
    try {
      const { score } = EMOTIONS.find((em) => em.key === emotion);
      const triggers = trigger ? [trigger] : [];
      const entry = await moodApi.create(score, triggers, journal);
      navigate(`/suggestion/${entry.id}`);
    } catch (err) {
      setError(err.message);
      setBusy(false);
    }
  };

  return (
    <div className="mx-auto max-w-md">
      <BackButton />
      <form onSubmit={handleSubmit} className="space-y-8">
        <section>
          <h2 className="mb-4 text-sm font-bold text-[#223843]">Select today's Emoji:</h2>
          <EmotionPicker value={emotion} onChange={setEmotion} />
        </section>

        <section>
          <h2 className="mb-3 text-sm font-bold text-[#223843]">Select trigger:</h2>
          <TriggerSelect value={trigger} onChange={setTrigger} />
        </section>

        <textarea
          className="min-h-[30vh] w-full rounded-xl border-none bg-[#93E1D8]/60 p-4 text-sm text-[#223843] placeholder-[#223843]/50 outline-none focus:ring-2 focus:ring-[#5fbfb2]"
          maxLength={10000}
          placeholder="Input journal entry here..."
          value={journal}
          onChange={(e) => setJournal(e.target.value)}
        />

        {error && <p className="text-center text-sm text-red-600">{error}</p>}

        <button
          type="submit"
          disabled={busy}
          className="w-full rounded-full bg-[#223843] py-3 font-medium text-white transition hover:bg-[#223843]/90 disabled:opacity-50"
        >
          {busy ? 'Saving…' : 'Save'}
        </button>
      </form>
    </div>
  );
}
