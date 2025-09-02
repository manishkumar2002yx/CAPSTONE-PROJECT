import { Component } from '@angular/core';
import { RouterOutlet, RouterLink } from '@angular/router';
@Component({ selector:'app-root', standalone:true, imports:[RouterOutlet,RouterLink], template:`
<header style="padding:12px;background:#f3f4f6"><a routerLink="/">Home</a> | <a routerLink="/apis">APIs</a></header>
<main style="padding:16px"><router-outlet></router-outlet></main>`}) export class RootComponent{}