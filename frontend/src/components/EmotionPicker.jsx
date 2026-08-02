/**
 * Original FeelBit emotion set (LogEmotion.fxml ToggleGroup):
 * mutually exclusive image toggle buttons. Mapped onto the
 * backend's 1-5 emojiScore so the API stays unchanged.
 */
export const EMOTIONS = [
  { key: 'happy',    emoji: '😄', score: 5, label: 'Happy' },
  { key: 'sad',      emoji: '😢', score: 1, label: 'Sad' },
  { key: 'bleh',     emoji: '😑', score: 3, label: 'Bleh' },
  { key: 'confused', emoji: '😕', score: 2, label: 'Confused' },
  { key: 'angry',    emoji: '😠', score: 1, label: 'Angry' },
  { key: 'praying',  emoji: '🙏', score: 4, label: 'Praying' },
];

export function emotionForScore(score) {
  // First emotion matching a score is used for read-only display
  return EMOTIONS.find((e) => e.score === score) ?? EMOTIONS[0];
}

export default function EmotionPicker({ value, onChange }) {
  return (
    <div className="flex flex-wrap justify-center gap-3" role="radiogroup" aria-label="Today's emotion">
      {EMOTIONS.map(({ key, emoji, label }) => {
        const selected = value === key;
        return (
          <button
            key={key}
            type="button"
            role="radio"
            aria-checked={selected}
            title={label}
            onClick={() => onChange(key)}
            className={`flex flex-col items-center gap-1 rounded-xl border-2 px-4 py-3 text-3xl transition ${
              selected
                ? 'border-[#93E1D8] bg-[#93E1D8]/20 scale-105'
                : 'border-transparent bg-transparent hover:border-[#93E1D8]/60'
            }`}
          >
            <span>{emoji}</span>
            <span className="text-xs text-[#223843]/70">{label}</span>
          </button>
        );
      })}
    </div>
  );
}
