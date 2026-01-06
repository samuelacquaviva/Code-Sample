import { Routes } from '@angular/router';

import { Home } from './pages/home/home.component';
import { Browse } from './pages/browsing/browse.component';
import { Checkout } from './pages/checkout/checkout.component';

export const routes: Routes = [
  {
    path: '',
    component: Home,
    title: 'Home',
  },
  {
    path: 'browse',
    component: Browse,
    title: 'Browse',
  },
  {
    path: 'checkout',
    component: Checkout,
    title: 'Checkout',
  },
];
