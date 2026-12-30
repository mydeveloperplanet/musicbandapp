import { ref } from 'vue';
import { songsApi } from '@/boot/api';
import type { SongInterface, SongRequestInterface } from '@/generated';

export function useSongs() {
  const songs = ref<SongInterface[]>([]);
  const loading = ref(false);
  const failed = ref(false);

  async function load() {
    loading.value = true;
    failed.value = false;
    try {
      const response = await songsApi.listSongs();
      songs.value = response.data.items;
    } catch {
      failed.value = true;
    } finally {
      loading.value = false;
    }
  }

  return { songs, loading, failed, load };
}

export async function fetchSong(id: string): Promise<SongInterface> {
  const response = await songsApi.getSong(id);
  return response.data;
}

export async function saveSong(
  id: string | undefined,
  request: SongRequestInterface,
): Promise<SongInterface> {
  const response = id ? await songsApi.updateSong(id, request) : await songsApi.createSong(request);
  return response.data;
}

export async function removeSong(id: string): Promise<void> {
  await songsApi.deleteSong(id);
}
