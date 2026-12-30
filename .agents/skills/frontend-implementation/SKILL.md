---
name: frontend-implementation
description: Implements or reviews the Vue 3 + Quasar frontend using the Composition API, Pinia, vue-i18n and the OpenAPI-generated typescript-axios client. Enforces strict UI rules (no colored left borders, minimal plain copy, no nested modals, badges only for exceptions, no layout shift, full-row click targets, one skeleton, WCAG 2.2 AA, responsive) and adds data-testid attributes for E2E tests. Use when the user asks to "implement the frontend", "build the UI for UC-xxx", "create a page/list/form/dialog", "review the UI", or "critique this screen".
---

# Frontend Implementation

Two modes: **Implement** (build UI for a use case) and **Review** (critique existing UI). Both use the same rules and checklist.

## Tech stack (fixed)

- Vue 3, **Composition API only**: `<script setup lang="ts">`. No Options API, no `defineComponent({ data() })`.
- Quasar 2 components, vue-router, TypeScript (strict).
- State: local `ref`/`computed` or composables in `src/composables/` (`useXxx.ts`). Pinia (`src/stores/`, setup-store syntax) only for state shared across pages.
- i18n: vue-i18n from the start. No hard-coded user-facing strings in templates or scripts; use `t('key')`. Messages in `src/i18n/<locale>/index.ts`.
- API: only through the generated typescript-axios client in `frontend/src/generated/` (models end in `Interface`). Never edit generated files. Never write raw `fetch`/axios calls. Regenerate after `api/openapi.yaml` changes: `./mvnw -pl frontend generate-sources` (repository root).
- Commands (from `frontend/`): `npm run lint:check`, `npm run typecheck`, `npm run dev`.

## Mode A: Implement

1. **Read inputs**: the use case spec (`docs/`), `api/openapi.yaml`, existing layouts, pages, components, composables and stores. Reuse before creating.
2. **Study real apps**: name 2–3 mature apps solving the same pattern (e.g. GitHub, Linear, Stripe, Gmail) and state which structure you copy. Copy structure, not decoration.
3. **Build** pages (`src/pages/`), components (`src/components/`), composables, routes, i18n keys.
   - Add `data-testid` to every interactive element and key region (`band-list`, `band-row-<id>`, `band-save-button`). Kebab-case, stable, never derived from translated text.
   - First real feature: remove Quasar starter content (`EssentialLink.vue`, `SecondPage.vue`, demo content in `IndexPage.vue` and `MainLayout.vue`) and their routes.
4. **Critique**: walk the checklist below and fix every violation.
5. **Then delete more**: a second pass whose only goal is removal — labels, helper text, icons, wrappers, options, props, components. If the screen still works without it, remove it.
6. **Verify**: `npm run lint:check` and `npm run typecheck` pass; check in the browser (Playwright) at 1280px and 375px wide, keyboard only, and with slow network for loading states.
7. **Tests**: add Vitest component/unit tests only when applicable — non-trivial composables or stores. UI behaviour is covered by E2E tests.

## Mode B: Review

Walk the checklist. Report each finding as `file:line — rule — concrete fix`. Lead with deletions. Do not change code unless asked.

## Rules

### 1. No colored left borders
No `border-left: 4px solid $primary` cards, callouts or list items. Create hierarchy with spacing, type size and weight.
- Don't: `<q-card style="border-left: 4px solid red">`
- Do: `<q-card flat bordered>` with a clear heading.

### 2. Delete extra text
No intro paragraphs ("Here you can manage your bands"), no labels repeating the page title, no placeholder that repeats the label, no tooltips on self-explanatory icons-with-text. Empty states: one short sentence plus the primary action.

### 3. Write plain copy
- Buttons are verb + object: "Save band", "Add member" — not "Submit", "OK", "Proceed".
- Sentence case. No exclamation marks, no jargon ("entity", "record", "payload"), no "please".
- Errors say what happened and what to do: "Name is required" / "Couldn't save. Check your connection and try again."
- All copy lives in i18n keys.

### 4. Critique it, then delete more
Every change goes through step 4 and 5 of Mode A. Fewer elements beat more explanation.

### 5. Never nest modals
A `q-dialog` never opens another `q-dialog`. Alternatives: a dedicated page/route, inline expansion, a stepper inside one dialog, or close the first before opening the next. Confirmations for destructive actions inside a dialog become an inline confirm state.

### 6. Badges are for exceptions
`q-badge`/`q-chip` marks deviations only ("Archived", "Failed", "Overdue"). Never badge the normal state ("Active", "OK"). If every row has a badge, remove the badges.

### 7. No layout shift
- Async regions reserve their final size (skeleton with the real layout).
- Images/avatars have fixed width and height.
- Form fields keep validation space reserved (`bottom-slots` / `hide-bottom-space` consistently).
- Buttons keep their width while loading (`:loading` on `q-btn`, never swap text for a spinner of different width).
- Don't insert banners above content after load; use `Notify` or reserved space.

### 8. Make the full row clickable
List and table rows navigate on click anywhere in the row: `<q-item clickable :to="...">` or `q-table` `@row-click`. No separate "View"/"Details" link. Secondary row actions use `@click.stop`. Rows must be keyboard reachable (Enter activates) and show hover/focus state.

### 9. Study real apps
See Mode A step 2. When unsure how a pattern should look, find how a mature product does it rather than inventing.

### 10. Use one skeleton
One shared `src/components/AppSkeleton.vue` (variants via props: `list`, `detail`, `form`) mirroring the final layout. No mix of spinners, progress bars and skeletons for page/section loading. `q-btn :loading` for actions is fine.

### 11. Accessibility — WCAG 2.2 AA
Everything keyboard operable with visible focus; focus moves into dialogs and returns to the trigger on close; every input has a label (not only a placeholder); icon-only buttons have `aria-label` (from i18n); text contrast ≥ 4.5:1; status not conveyed by color alone; targets ≥ 24×24 px.

### 12. Responsive — desktop and mobile
Works at 375px and 1280px+. Use Quasar grid/breakpoints (`col-12 col-md-6`, `$q.screen`). Tables collapse to lists or `grid` mode on small screens. No horizontal scroll on the page.

## Composition API pattern

```vue
<script setup lang="ts">
import { onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { useBands } from 'src/composables/useBands';
import AppSkeleton from 'src/components/AppSkeleton.vue';

const { t } = useI18n();
const { bands, loading, load } = useBands();
const search = ref('');

onMounted(load);
</script>

<template>
  <q-page padding>
    <h1 class="text-h5">{{ t('bands.title') }}</h1>
    <AppSkeleton v-if="loading" variant="list" />
    <q-list v-else bordered separator data-testid="band-list">
      <q-item
        v-for="band in bands"
        :key="band.id"
        clickable
        :to="{ name: 'band-detail', params: { id: band.id } }"
        :data-testid="`band-row-${band.id}`"
      >
        <q-item-section>{{ band.name }}</q-item-section>
        <q-item-section v-if="band.archived" side>
          <q-badge :label="t('bands.archived')" />
        </q-item-section>
      </q-item>
    </q-list>
  </q-page>
</template>
```

Composables wrap the generated client, expose `ref`s plus actions, and handle errors (map to i18n messages, show via `Notify`).

## Checklist (all must be ticked before reporting done)

- [ ] No colored left borders
- [ ] Extra text deleted; second deletion pass done
- [ ] Plain copy, verb-first buttons, actionable errors
- [ ] No nested modals
- [ ] Badges only for exceptions
- [ ] No layout shift (skeletons sized, images sized, buttons stable, validation space reserved)
- [ ] Full rows clickable, secondary actions `.stop`, keyboard reachable
- [ ] Real-app references named
- [ ] Only `AppSkeleton` used for loading regions
- [ ] WCAG 2.2 AA checked (keyboard, focus return, labels, contrast)
- [ ] Verified at 375px and 1280px
- [ ] Composition API (`<script setup lang="ts">`) everywhere
- [ ] All strings via vue-i18n
- [ ] API only via generated client; regenerated if spec changed
- [ ] `data-testid` on interactive elements and key regions
- [ ] `npm run lint:check` and `npm run typecheck` pass
- [ ] Component tests added where logic warrants it
