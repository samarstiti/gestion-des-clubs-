import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './auth/login/login.component';
import { SignupComponent } from './auth/signup/signup.component';
import { HomeComponent } from './home/home.component';
import { AdminGuard } from './services/admin.guard'; 
import { AdminUsersComponent } from './admin/admin-users/admin-users.component';
import { AdminGuard } from './services/admin.guard'; 

import { ListComponent } from './club/list/list.component';
import { FormComponent } from './club/form/form.component';

const routes: Routes = [
  { path: '', component: LoginComponent },
  { path: 'signup', component: SignupComponent },
  { path: 'login', component: LoginComponent},
  { path: 'home', component: HomeComponent },
  { path: 'admin/users', component: AdminUsersComponent, canActivate: [AdminGuard] }

];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
