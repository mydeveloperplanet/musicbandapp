import { isAxiosError } from 'axios';
import type { FieldErrorInterface, ValidationProblemInterface } from '@/generated';

export function httpStatus(error: unknown): number | undefined {
  return isAxiosError(error) ? error.response?.status : undefined;
}

export function fieldErrors(error: unknown): FieldErrorInterface[] {
  if (!isAxiosError<ValidationProblemInterface>(error)) {
    return [];
  }
  return error.response?.data?.errors ?? [];
}
