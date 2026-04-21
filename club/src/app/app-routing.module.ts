import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './auth/login/login.component';
import { SignupComponent } from './auth/signup/signup.component';
import { HomeComponent } from './home/home.component';
import { AdminGuard } from './services/admin.guard'; 
import { AdminUsersComponent } from './admin/admin-users/admin-users.component';
import { AdminHomeComponent } from './admin/admin-home/admin-home.component';

import { ListComponent } from './club/list/list.component';
import { FormComponent } from './club/form/form.component';

const routes: Routes = [
  { path: '', component: LoginComponent },
  { path: 'signup', component: SignupComponent },
  { path: 'login', component: LoginComponent},
  { path: 'home', component: HomeComponent },
 {
  path: 'admin',
  canActivate: [AdminGuard],
  children: [

    { path: '', component: AdminHomeComponent },

    { path: 'users', component: AdminUsersComponent },

    // ===== CLUBS (EXISTANTS) =====
    { path: 'clubs', component: ListComponent },
    { path: 'clubs/form', component: FormComponent }

  ]
}


];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
