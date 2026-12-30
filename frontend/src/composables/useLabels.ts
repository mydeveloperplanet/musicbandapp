import { ref } from 'vue';
import { labelsApi } from '@/boot/api';
import type { LabelInterface } from '@/generated';

export function useLabels() {
  const labels = ref<LabelInterface[]>([]);
  const loading = ref(false);
  const failed = ref(false);

  async function load() {
    loading.value = true;
    failed.value = false;
    try {
      const response = await labelsApi.listLabels();
      labels.value = response.data.items;
    } catch {
      failed.value = true;
    } finally {
      loading.value = false;
    }
  }

  async function create(name: string) {
    await labelsApi.createLabel({ name });
    await load();
  }

  async function rename(id: string, name: string) {
    await labelsApi.updateLabel(id, { name });
    await load();
  }

  async function remove(id: string) {
    await labelsApi.deleteLabel(id);
    await load();
  }

  return { labels, loading, failed, load, create, rename, remove };
}
