<script setup lang="ts">
import { useI18n } from 'vue-i18n';

const { t } = useI18n();
</script>

<template>
  <q-layout view="hHh lpr fff">
    <q-header bordered class="bg-white text-dark">
      <q-toolbar class="app-container">
        <q-toolbar-title class="text-weight-medium" data-testid="app-title">{{ t('app.title') }}</q-toolbar-title>
        <q-tabs no-caps shrink inline-label active-color="primary" indicator-color="primary">
          <q-route-tab
            :to="{ name: 'songs' }"
            :label="t('app.songs')"
            exact
            data-testid="nav-songs"
          />
          <q-route-tab :to="{ name: 'labels' }" :label="t('app.labels')" data-testid="nav-labels" />
        </q-tabs>
      </q-toolbar>
    </q-header>

    <q-page-container>
      <router-view />
    </q-page-container>
  </q-layout>
</template>
