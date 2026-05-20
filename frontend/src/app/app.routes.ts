import { Routes } from '@angular/router';
import { DashboardComponent } from './views/dashboard/dashboard';
import { ProductosComponent } from './views/productos/productos';
import { RecomendacionesComponent } from './views/recomendaciones/recomendaciones';
import { VentasComponent } from './views/ventas/ventas';
import { HistorialVentasComponent } from './views/historial-ventas/historial-ventas';
import { AsistenteComponent } from './views/asistente/asistente';
import { PerfilComponent } from './views/perfil/perfil';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'dashboard',
    pathMatch: 'full'
  },
  {
    path: 'dashboard',
    component: DashboardComponent
  },
  {
    path: 'productos',
    component: ProductosComponent
  },
  {
    path: 'ventas',
    component: VentasComponent
  },
  {
    path: 'historial-ventas',
    component: HistorialVentasComponent
  },
  {
    path: 'recomendaciones',
    component: RecomendacionesComponent
  },
  {
    path: 'asistente',
    component: AsistenteComponent
  },
  {
    path: 'perfil',
    component: PerfilComponent
  },
  {
    path: '**',
    redirectTo: 'dashboard'
  }
];