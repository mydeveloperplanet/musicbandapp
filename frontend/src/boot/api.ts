import { defineBoot } from '#q-app';
import { Configuration, LabelsApi, SongsApi } from '@/generated';

const configuration = new Configuration({ basePath: '/api' });

export const songsApi = new SongsApi(configuration);
export const labelsApi = new LabelsApi(configuration);

export default defineBoot(() => {});
