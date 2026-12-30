<script setup lang="ts">
import { onMounted } from 'vue';
import { useI18n } from 'vue-i18n';
import AppSkeleton from '@/components/AppSkeleton.vue';
import { useSongs } from '@/composables/useSongs';
import { formatLength } from '@/utils/length';

const { t } = useI18n();
const { songs, loading, failed, load } = useSongs();

onMounted(load);
</script>

<template>
  <q-page padding class="app-container">
    <div class="row items-center q-mb-md">
      <h1 class="text-h5 q-my-none col">{{ t('songs.title') }}</h1>
      <q-btn
        color="primary"
        unelevated
        no-caps
        icon="add"
        :label="t('songs.add')"
        :to="{ name: 'song-new' }"
        data-testid="song-add-button"
      />
    </div>

    <AppSkeleton v-if="loading" variant="list" />

    <div v-else-if="failed" class="q-py-xl text-center" role="alert" data-testid="song-list-error">
      <p>{{ t('songs.loadError') }}</p>
      <q-btn
        outline
        no-caps
        color="primary"
        :label="t('songs.retry')"
        data-testid="song-list-retry-button"
        @click="load"
      />
    </div>

    <p v-else-if="songs.length === 0" class="q-py-xl text-center" data-testid="song-list-empty">
      {{ t('songs.empty') }}
    </p>

    <q-list v-else bordered separator data-testid="song-list">
      <q-item
        v-for="song in songs"
        :key="song.id"
        clickable
        :to="{ name: 'song-edit', params: { id: song.id } }"
        :data-testid="`song-row-${song.id}`"
      >
        <q-item-section>
          <q-item-label class="text-weight-medium" data-testid="song-title">
            {{ song.title }}
          </q-item-label>
          <q-item-label caption data-testid="song-artist">{{ song.artist }}</q-item-label>
          <div v-if="song.labels.length" class="q-mt-xs" data-testid="song-labels">
            <q-chip
              v-for="label in song.labels"
              :key="label.id"
              dense
              square
              size="sm"
              class="q-ml-none"
              :data-testid="`song-label-${label.id}`"
            >
              {{ label.name }}
            </q-chip>
          </div>
        </q-item-section>
        <q-item-section side top>
          <span class="text-body2" data-testid="song-length">
            {{ formatLength(song.length_seconds) }}
          </span>
        </q-item-section>
      </q-item>
    </q-list>
  </q-page>
</template>
