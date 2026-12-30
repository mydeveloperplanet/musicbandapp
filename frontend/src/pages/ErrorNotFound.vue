<script setup lang="ts">
import { useI18n } from 'vue-i18n';

const { t } = useI18n();
</script>

<template>
  <div class="fullscreen text-center q-pa-md flex flex-center">
    <div>
      <h1 class="text-h4">{{ t('notFound.title') }}</h1>
      <q-btn
        color="primary"
        unelevated
        no-caps
        :to="{ name: 'songs' }"
        :label="t('notFound.back')"
        data-testid="not-found-back-button"
      />
    </div>
  </div>
</template>
