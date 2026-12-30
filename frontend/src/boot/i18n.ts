import { defineBoot } from '#q-app';
import { createI18n } from 'vue-i18n';
import messages from '@/i18n';

export type MessageSchema = (typeof messages)['en-US'];

declare module 'vue-i18n' {
  // eslint-disable-next-line @typescript-eslint/no-empty-object-type
  export interface DefineLocaleMessage extends MessageSchema {}
}

export const i18n = createI18n<{ message: MessageSchema }, 'en-US', false>({
  locale: 'en-US',
  legacy: false,
  messages,
});

export default defineBoot(({ app }) => {
  app.use(i18n);
});
