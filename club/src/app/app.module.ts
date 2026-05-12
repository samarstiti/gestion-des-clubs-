import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { AppComponent } from './app.component';
import { AppRoutingModule } from './app-routing.module';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { LoginComponent } from './auth/login/login.component';
import { SignupComponent } from './auth/signup/signup.component';
//import { HomeComponent } from './home/home.component';
import { AdminUsersComponent } from './admin/admin-users/admin-users.component';

import { AdminHomeComponent } from './admin/admin-home/admin-home.component';
import { ListComponent } from './club/list/list.component';
import { FormComponent } from './club/form/form.component';
import { HeaderComponent } from './shared/header/header.component';
import { NavbarComponent } from './admin/navbar/navbar.component';
import { HomeEtudiantComponent } from './home-etudiant/home-etudiant.component';
import { HomeResponsableComponent } from './home-responsable/home-responsable.component';




@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    SignupComponent,
    //HomeComponent,
    AdminUsersComponent,

    AdminHomeComponent,
    ListComponent,
    FormComponent,
    HeaderComponent,
    NavbarComponent,
    HomeEtudiantComponent,
    HomeResponsableComponent,
 

  ],

  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule,
    HttpClientModule
  ],

  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }