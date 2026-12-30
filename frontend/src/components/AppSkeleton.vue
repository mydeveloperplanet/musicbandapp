<script setup lang="ts">
withDefaults(defineProps<{ variant?: 'list' | 'form'; rows?: number }>(), {
  variant: 'list',
  rows: 5,
});
</script>

<template>
  <div data-testid="app-skeleton" aria-busy="true">
    <q-list v-if="variant === 'list'" bordered separator>
      <q-item v-for="n in rows" :key="n" class="skeleton-row">
        <q-item-section>
          <q-skeleton type="text" width="40%" />
          <q-skeleton type="text" width="25%" />
        </q-item-section>
        <q-item-section side>
          <q-skeleton type="text" width="3em" />
        </q-item-section>
      </q-item>
    </q-list>
    <div v-else class="q-gutter-y-md">
      <q-skeleton v-for="n in 4" :key="n" type="QInput" height="56px" />
      <q-skeleton type="QBtn" width="8em" />
    </div>
  </div>
</template>

<style scoped>
.skeleton-row {
  min-height: 64px;
}
</style>
