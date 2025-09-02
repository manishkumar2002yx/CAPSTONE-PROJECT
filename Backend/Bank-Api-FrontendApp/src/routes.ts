import { Routes } from '@angular/router';
import { ApisPage } from './app/pages/apis.page';
import { DashboardPage } from './app/pages/dashboard.page';
export const routes: Routes = [
  { path: '', component: ApisPage },
  { path: 'apis', component: ApisPage },
];