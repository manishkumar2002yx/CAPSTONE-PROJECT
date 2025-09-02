
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../core/auth.service';
@Component({
  standalone: true,
  selector: 'app-apis',
  template: `
  <section style="max-width:420px;margin-bottom:12px;border:1px solid #eee;padding:8px;">
    <h3>Login</h3>
    <form (ngSubmit)="doLogin()">
      <input [(ngModel)]="username" name="username" placeholder="username" />
      <input [(ngModel)]="password" name="password" type="password" placeholder="password" />
      <button type="submit">Login</button>
      <button type="button" (click)="logout()">Logout</button>
    </form>
  </section>

  <h2>APIs</h2>
  <div *ngFor="let e of apis">
    <div style="border:1px solid #ddd;padding:8px;margin:6px">
      <strong>{{e.http}}</strong> <code>{{e.path}}</code> — {{e.controller}} / {{e.method}}
    </div>
  </div>`,
  styles:[]
})
export class ApisPage {
  username=''; password='';
  constructor(private auth: AuthService){ fetch('/assets/apis.json').then(r=>r.json()).then(j=>this.apis=j); }
  doLogin(){ this.auth.login({username:this.username,password:this.password}).subscribe({next:()=>alert('Logged in'), error:()=>alert('Login failed')}); }
  logout(){ this.auth.logout(); alert('Logged out'); }

  apis = [];
  constructor(){ fetch('/assets/apis.json').then(r=>r.json()).then(j=>this.apis=j); }
}
