<script setup lang="ts">
import { nextTick, onMounted, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { Notify } from 'quasar';
import AppSkeleton from '@/components/AppSkeleton.vue';
import { useLabels } from '@/composables/useLabels';
import type { LabelInterface } from '@/generated';
import { fieldErrors, httpStatus } from '@/utils/problem';

const MAX_LENGTH = 30;

const { t } = useI18n();
const { labels, loading, failed, load, create, rename, remove } = useLabels();

const newName = ref('');
const newError = ref('');
const creating = ref(false);

const editingId = ref<string | null>(null);
const editName = ref('');
const editError = ref('');
const renaming = ref(false);
const editInputs = ref<Record<string, { focus: () => void } | null>>({});

const deletingId = ref<string | null>(null);
const deleteBusy = ref(false);
const deleteError = ref('');
const deleteErrorId = ref<string | null>(null);

function validate(name: string): string {
  const trimmed = name.trim();
  if (trimmed === '') return t('validation.labelRequired');
  if (trimmed.length > MAX_LENGTH) return t('validation.max30');
  return '';
}

function saveErrorMessage(error: unknown): string {
  const status = httpStatus(error);
  if (status === 409) return t('labels.duplicate');
  if (status === 400) return fieldErrors(error)[0]?.message ?? t('labels.saveError');
  return t('labels.saveError');
}

async function submitNew() {
  newError.value = validate(newName.value);
  if (newError.value) return;
  creating.value = true;
  try {
    await create(newName.value.trim());
    newName.value = '';
    Notify.create({ type: 'positive', message: t('labels.created') });
  } catch (error) {
    newError.value = saveErrorMessage(error);
  } finally {
    creating.value = false;
  }
}

async function startEdit(label: LabelInterface) {
  deletingId.value = null;
  editingId.value = label.id;
  editName.value = label.name;
  editError.value = '';
  await nextTick();
  editInputs.value[label.id]?.focus();
}

function cancelEdit() {
  deleteErrorId.value = null;
  editingId.value = null;
  editError.value = '';
}

async function submitRename(label: LabelInterface) {
  editError.value = validate(editName.value);
  if (editError.value) return;
  if (editName.value.trim() === label.name) {
    cancelEdit();
    return;
  }
  renaming.value = true;
  try {
    await rename(label.id, editName.value.trim());
    cancelEdit();
    Notify.create({ type: 'positive', message: t('labels.renamed') });
  } catch (error) {
    editError.value = saveErrorMessage(error);
  } finally {
    renaming.value = false;
  }
}

function startDelete(label: LabelInterface) {
  cancelEdit();
  deletingId.value = label.id;
  deleteErrorId.value = null;
}

async function confirmDelete(label: LabelInterface) {
  deleteBusy.value = true;
  try {
    await remove(label.id);
    deletingId.value = null;
    Notify.create({ type: 'positive', message: t('labels.deleted') });
  } catch (error) {
    deleteError.value = httpStatus(error) === 409 ? t('labels.inUse') : t('labels.deleteError');
    deleteErrorId.value = label.id;
    deletingId.value = null;
  } finally {
    deleteBusy.value = false;
  }
}

onMounted(load);
</script>

<template>
  <q-page padding class="app-container">
    <h1 class="text-h5 q-mt-none q-mb-md">{{ t('labels.title') }}</h1>

    <q-form
      class="row items-start q-gutter-sm q-mb-md"
      novalidate
      data-testid="label-new-form"
      @submit="submitNew"
    >
      <q-input
        v-model="newName"
        outlined
        dense
        class="col-grow"
        :label="t('labels.newName')"
        :maxlength="MAX_LENGTH + 10"
        :error="!!newError"
        :error-message="newError"
        bottom-slots
        data-testid="label-new-input"
        @update:model-value="newError = ''"
      />
      <q-btn
        type="submit"
        color="primary"
        unelevated
        no-caps
        :label="t('labels.add')"
        :loading="creating"
        class="add-button"
        data-testid="label-add-button"
      />
    </q-form>

    <AppSkeleton v-if="loading && labels.length === 0" variant="list" />

    <div v-else-if="failed" class="q-py-xl text-center" role="alert" data-testid="label-list-error">
      <p>{{ t('labels.loadError') }}</p>
      <q-btn outline no-caps color="primary" :label="t('songs.retry')" @click="load" />
    </div>

    <p v-else-if="labels.length === 0" class="q-py-xl text-center" data-testid="label-list-empty">
      {{ t('labels.empty') }}
    </p>

    <q-list v-else bordered separator data-testid="label-list">
      <q-item
        v-for="label in labels"
        :key="label.id"
        :clickable="editingId !== label.id"
        class="label-row"
        :data-testid="`label-row-${label.id}`"
        @click="editingId !== label.id && startEdit(label)"
      >
        <q-item-section v-if="editingId === label.id">
          <q-form class="row items-start q-gutter-sm" novalidate @submit="submitRename(label)">
            <q-input
              :ref="(el) => (editInputs[label.id] = el as unknown as { focus: () => void } | null)"
              v-model="editName"
              outlined
              dense
              class="col-grow"
              :label="t('labels.name')"
              :error="!!editError"
              :error-message="editError"
              bottom-slots
              data-testid="label-rename-input"
              @update:model-value="editError = ''"
              @keyup.esc="cancelEdit"
            />
            <q-btn
              type="submit"
              color="primary"
              unelevated
              no-caps
              :label="t('labels.save')"
              :loading="renaming"
              data-testid="label-rename-save-button"
            />
            <q-btn
              flat
              no-caps
              :label="t('common.cancel')"
              data-testid="label-rename-cancel-button"
              @click.stop="cancelEdit"
            />
          </q-form>
        </q-item-section>

        <template v-else>
          <q-item-section>
            <q-item-label data-testid="label-name">{{ label.name }}</q-item-label>
            <q-item-label
              v-if="deleteErrorId === label.id"
              caption
              class="text-negative"
              role="alert"
              data-testid="label-delete-error"
            >
              {{ deleteError }}
            </q-item-label>
          </q-item-section>
          <q-item-section side>
            <div v-if="deletingId === label.id" class="row items-center q-gutter-sm no-wrap">
              <span class="text-body2 gt-xs">{{
                t('labels.deleteConfirm', { name: label.name })
              }}</span>
              <q-btn
                color="negative"
                unelevated
                dense
                no-caps
                class="q-px-sm"
                :label="t('labels.deleteConfirmButton')"
                :loading="deleteBusy"
                data-testid="label-delete-confirm-button"
                @click.stop="confirmDelete(label)"
              />
              <q-btn
                flat
                dense
                no-caps
                class="q-px-sm"
                :label="t('common.cancel')"
                data-testid="label-delete-cancel-button"
                @click.stop="deletingId = null"
              />
            </div>
            <q-btn
              v-else
              flat
              round
              dense
              icon="delete_outline"
              :aria-label="t('labels.delete', { name: label.name })"
              data-testid="label-delete-button"
              @click.stop="startDelete(label)"
            />
          </q-item-section>
        </template>
      </q-item>
    </q-list>
  </q-page>
</template>

<style scoped>
.label-row {
  min-height: 56px;
}
.add-button {
  height: 40px;
}
</style>
