const LENGTH_PATTERN = /^([0-5]?\d):([0-5]\d)$/;

export type LengthParseResult =
  { ok: true; seconds: number } | { ok: false; error: 'required' | 'format' | 'positive' };

export function parseLength(input: string): LengthParseResult {
  const value = input.trim();
  if (value === '') {
    return { ok: false, error: 'required' };
  }
  const match = LENGTH_PATTERN.exec(value);
  if (!match) {
    return { ok: false, error: 'format' };
  }
  const seconds = Number(match[1]) * 60 + Number(match[2]);
  if (seconds === 0) {
    return { ok: false, error: 'positive' };
  }
  return { ok: true, seconds };
}

export function formatLength(totalSeconds: number): string {
  const minutes = Math.floor(totalSeconds / 60);
  const seconds = totalSeconds % 60;
  return `${minutes}:${String(seconds).padStart(2, '0')}`;
}
