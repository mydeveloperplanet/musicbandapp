<script setup lang="ts">
import { computed, onMounted, reactive, ref } from 'vue';
import { useRouter } from 'vue-router';
import { useI18n } from 'vue-i18n';
import { Notify } from 'quasar';
import AppSkeleton from '@/components/AppSkeleton.vue';
import { fetchSong, removeSong, saveSong } from '@/composables/useSongs';
import { useLabels } from '@/composables/useLabels';
import { formatLength, parseLength } from '@/utils/length';
import { fieldErrors, httpStatus } from '@/utils/problem';

const props = defineProps<{ id?: string }>();

const { t } = useI18n();
const router = useRouter();
const { labels, load: loadLabels } = useLabels();

const isEdit = computed(() => props.id !== undefined);
const loading = ref(false);
const saving = ref(false);
const deleting = ref(false);
const confirmingDelete = ref(false);
const formError = ref('');

const form = reactive({ artist: '', title: '', length: '', labels: [] as LabelOption[] });
const serverErrors = reactive<Record<string, string>>({});

type LabelOption = { label: string; value: string };

type FieldKey = 'artist' | 'title' | 'length';

function textError(value: string, required: string): string {
  const trimmed = value.trim();
  if (trimmed === '') return t(required);
  if (trimmed.length > 255) return t('validation.max255');
  return '';
}

function lengthError(value: string): string {
  const result = parseLength(value);
  if (result.ok) return '';
  return {
    required: t('validation.lengthRequired'),
    format: t('validation.lengthFormat'),
    positive: t('validation.lengthPositive'),
    range: t('validation.lengthMax'),
  }[result.error];
}

const touched = reactive<Record<FieldKey, boolean>>({ artist: false, title: false, length: false });

const errors = computed<Record<FieldKey, string>>(() => ({
  artist: serverErrors.artist || textError(form.artist, 'validation.artistRequired'),
  title: serverErrors.title || textError(form.title, 'validation.titleRequired'),
  length: serverErrors.length_seconds || lengthError(form.length),
}));

function shownError(field: FieldKey): string {
  return touched[field] ? errors.value[field] : '';
}

function clearServerError(field: string) {
  delete serverErrors[field];
  formError.value = '';
}

const labelOptions = computed<LabelOption[]>(() =>
  labels.value.map((l) => ({ label: l.name, value: l.id })),
);
const filteredOptions = ref<LabelOption[]>([]);

function filterLabels(input: string, update: (fn: () => void) => void) {
  update(() => {
    const needle = input.toLowerCase();
    filteredOptions.value = labelOptions.value.filter((o) =>
      o.label.toLowerCase().includes(needle),
    );
  });
}

function goToList() {
  void router.push({ name: 'songs' });
}

async function load() {
  loading.value = true;
  try {
    const labelsLoad = loadLabels();
    if (props.id) {
      const song = await fetchSong(props.id);
      form.artist = song.artist;
      form.title = song.title;
      form.length = formatLength(song.length_seconds);
      form.labels = song.labels.map((l) => ({ label: l.name, value: l.id }));
    }
    await labelsLoad;
  } catch (error) {
    Notify.create({
      type: 'negative',
      message: httpStatus(error) === 404 ? t('songs.notFound') : t('common.networkError'),
    });
    goToList();
  } finally {
    loading.value = false;
  }
}

async function save() {
  touched.artist = touched.title = touched.length = true;
  const parsed = parseLength(form.length);
  if (errors.value.artist || errors.value.title || !parsed.ok) return;

  saving.value = true;
  formError.value = '';
  try {
    await saveSong(props.id, {
      artist: form.artist.trim(),
      title: form.title.trim(),
      length_seconds: parsed.seconds,
      label_ids: form.labels.map((l) => l.value),
    });
    Notify.create({ type: 'positive', message: t('songs.saved') });
    goToList();
  } catch (error) {
    const status = httpStatus(error);
    if (status === 409) {
      formError.value = t('songs.duplicate');
    } else if (status === 400) {
      const fieldList = fieldErrors(error);
      fieldList.forEach((e) => (serverErrors[e.field] = e.message));
      if (fieldList.some((e) => e.field === 'label_ids') || fieldList.length === 0) {
        formError.value =
          fieldList.find((e) => e.field === 'label_ids')?.message ?? t('songs.saveError');
        void loadLabels();
      }
    } else if (status === 404) {
      Notify.create({ type: 'negative', message: t('songs.notFound') });
      goToList();
    } else {
      formError.value = t('songs.saveError');
    }
  } finally {
    saving.value = false;
  }
}

async function confirmDelete() {
  if (!props.id) return;
  deleting.value = true;
  try {
    await removeSong(props.id);
    Notify.create({ type: 'positive', message: t('songs.deleted') });
    goToList();
  } catch (error) {
    if (httpStatus(error) === 404) {
      goToList();
    } else {
      formError.value = t('songs.deleteError');
    }
  } finally {
    deleting.value = false;
    confirmingDelete.value = false;
  }
}

onMounted(load);
</script>

<template>
  <q-page padding class="app-container">
    <h1 class="text-h5 q-mt-none q-mb-md">
      {{ isEdit ? t('songs.editTitle') : t('songs.newTitle') }}
    </h1>

    <AppSkeleton v-if="loading" variant="form" />

    <q-form
      v-else
      class="song-form q-gutter-y-sm"
      novalidate
      data-testid="song-form"
      @submit="save"
    >
      <q-input
        v-model="form.artist"
        outlined
        autofocus
        :label="t('songs.artist')"
        :error="!!shownError('artist')"
        :error-message="shownError('artist')"
        bottom-slots
        data-testid="song-artist-input"
        @update:model-value="clearServerError('artist')"
        @blur="touched.artist = true"
      />
      <q-input
        v-model="form.title"
        outlined
        :label="t('songs.songTitle')"
        :error="!!shownError('title')"
        :error-message="shownError('title')"
        bottom-slots
        data-testid="song-title-input"
        @update:model-value="clearServerError('title')"
        @blur="touched.title = true"
      />
      <q-input
        v-model="form.length"
        outlined
        class="length-input"
        inputmode="numeric"
        :label="t('songs.length')"
        :hint="t('songs.lengthHint')"
        :error="!!shownError('length')"
        :error-message="shownError('length')"
        bottom-slots
        data-testid="song-length-input"
        @update:model-value="clearServerError('length_seconds')"
        @blur="touched.length = true"
      />
      <q-select
        v-model="form.labels"
        outlined
        multiple
        use-chips
        use-input
        input-debounce="0"
        :options="filteredOptions"
        :label="t('songs.labels')"
        :hint="labelOptions.length === 0 ? t('songs.noLabels') : undefined"
        bottom-slots
        data-testid="song-labels-select"
        @filter="filterLabels"
        @update:model-value="clearServerError('label_ids')"
      />

      <div class="form-error text-negative" role="alert" data-testid="song-form-error">
        {{ formError }}
      </div>

      <div class="row items-center q-gutter-sm">
        <q-btn
          type="submit"
          color="primary"
          unelevated
          no-caps
          :label="t('songs.save')"
          :loading="saving"
          data-testid="song-save-button"
        />
        <q-btn
          flat
          no-caps
          :label="t('common.cancel')"
          :to="{ name: 'songs' }"
          data-testid="song-cancel-button"
        />
        <q-space />
        <template v-if="isEdit">
          <template v-if="confirmingDelete">
            <span class="text-body2">{{ t('songs.deleteConfirm') }}</span>
            <q-btn
              color="negative"
              unelevated
              no-caps
              :label="t('songs.deleteConfirmButton')"
              :loading="deleting"
              data-testid="song-delete-confirm-button"
              @click="confirmDelete"
            />
            <q-btn
              flat
              no-caps
              :label="t('common.cancel')"
              data-testid="song-delete-cancel-button"
              @click="confirmingDelete = false"
            />
          </template>
          <q-btn
            v-else
            flat
            no-caps
            color="negative"
            :label="t('songs.delete')"
            data-testid="song-delete-button"
            @click="confirmingDelete = true"
          />
        </template>
      </div>
    </q-form>
  </q-page>
</template>

<style scoped>
.song-form {
  max-width: 560px;
}
.length-input {
  max-width: 160px;
}
.form-error {
  min-height: 1.5em;
}
</style>
