import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './auth/login/login.component';
import { SignupComponent } from './auth/signup/signup.component';
//import { HomeComponent } from './home/home.component';
//import { AdminGuard } from './services/admin.guard'; 
import { AdminUsersComponent } from './admin/admin-users/admin-users.component';
import { AdminHomeComponent} from './admin/admin-home/admin-home.component'; 
import { ListComponent } from './club/list/list.component';
import { FormComponent } from './club/form/form.component';
import { NavbarComponent } from './admin/navbar/navbar.component';
import { HomeEtudiantComponent } from './home-etudiant/home-etudiant.component';
import { HomeResponsableComponent } from './home-responsable/home-responsable.component';


const routes: Routes = [
  { path: '', component: LoginComponent },
  { path: 'signup', component: SignupComponent },
  { path: 'login', component: LoginComponent},
  //{ path: 'home', component: HomeComponent },
  { path: 'home-etudiant', component: HomeEtudiantComponent },
  { path: 'home-responsable', component: HomeResponsableComponent },
 
  {
  path: 'admin',
  //canActivate: [AdminGuard],
  children: [

    { path: 'admin-home', component: AdminHomeComponent },

    { path: 'users', component: AdminUsersComponent },

    { path: 'clubs', component: ListComponent },

    { path: 'clubs/form', component: FormComponent,
    
     },
     {path: 'navbar', component: NavbarComponent
     }
    
  ]
}

];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
