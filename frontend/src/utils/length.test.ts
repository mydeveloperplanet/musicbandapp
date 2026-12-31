import { describe, expect, it } from 'vitest';
import { formatLength, parseLength } from './length';

describe('parseLength', () => {
  it.each([
    ['3:45', 225],
    ['0:59', 59],
    ['12:00', 720],
    ['59:59', 3599],
    ['5:28', 328],
    [' 4:05 ', 245],
  ])('accepts %s as %i seconds', (input, seconds) => {
    expect(parseLength(input)).toEqual({ ok: true, seconds });
  });

  it.each(['3', '3:6', '3:60', 'abc', '-1:30', '3.45', '100:00', '3:045'])(
    'rejects %s as wrong format',
    (input) => {
      expect(parseLength(input)).toEqual({ ok: false, error: 'format' });
    },
  );

  it('rejects 0:00 as not positive', () => {
    expect(parseLength('0:00')).toEqual({ ok: false, error: 'positive' });
  });

  it.each(['60:00', '99:59'])('rejects %s as out of range', (input) => {
    expect(parseLength(input)).toEqual({ ok: false, error: 'range' });
  });

  it.each(['', '   '])('rejects %j as required', (input) => {
    expect(parseLength(input)).toEqual({ ok: false, error: 'required' });
  });
});

describe('formatLength', () => {
  it.each([
    [328, '5:28'],
    [245, '4:05'],
    [59, '0:59'],
    [3599, '59:59'],
    [720, '12:00'],
  ])('formats %i as %s', (seconds, expected) => {
    expect(formatLength(seconds)).toBe(expected);
  });
});
