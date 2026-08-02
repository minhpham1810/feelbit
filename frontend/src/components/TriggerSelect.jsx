/**
 * Original FeelBit trigger UX: a single-selection ComboBox
 * (LogEmotion.fxml triggerChoiceBox), not multi-select chips.
 */
export const TRIGGER_OPTIONS = ['Work', 'Relationships', 'Sleep', 'Health', 'Finances', 'Social'];

export default function TriggerSelect({ value, onChange }) {
  return (
    <select
      value={value ?? ''}
      onChange={(e) => onChange(e.target.value || null)}
      className="w-full rounded-lg border border-[#93E1D8] bg-white px-3 py-2 text-sm text-[#223843] outline-none focus:border-[#5fbfb2]"
    >
      <option value="">Select trigger…</option>
      {TRIGGER_OPTIONS.map((t) => (
        <option key={t} value={t}>{t}</option>
      ))}
    </select>
  );
}
