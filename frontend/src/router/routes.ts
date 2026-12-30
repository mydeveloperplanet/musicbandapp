import type { RouteRecordRaw } from 'vue-router';

const routes: RouteRecordRaw[] = [
  {
    path: '/',
    component: () => import('@/layouts/MainLayout.vue'),
    children: [
      { path: '', name: 'songs', component: () => import('@/pages/SongListPage.vue') },
      { path: 'songs/new', name: 'song-new', component: () => import('@/pages/SongEditPage.vue') },
      {
        path: 'songs/:id',
        name: 'song-edit',
        component: () => import('@/pages/SongEditPage.vue'),
        props: true,
      },
      { path: 'labels', name: 'labels', component: () => import('@/pages/LabelsPage.vue') },
    ],
  },

  {
    path: '/:catchAll(.*)*',
    component: () => import('@/pages/ErrorNotFound.vue'),
  },
];

export default routes;
