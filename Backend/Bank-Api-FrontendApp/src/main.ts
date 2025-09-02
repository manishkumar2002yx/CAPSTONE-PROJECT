import { httpInterceptorProviders } from './app/core/interceptor-provider';
import { bootstrapApplication } from '@angular/platform-browser';
import { provideRouter } from '@angular/router';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { HTTP_INTERCEPTORS } from '@angular/common/http';
import { AuthInterceptor } from './app/core/auth.interceptor';
import { routes } from './routes';
import { RootComponent } from './root.component';
bootstrapApplication(RootComponent, { providers: [ provideHttpClient(withInterceptors([AuthInterceptor])), provideRouter(routes), { provide: HTTP_INTERCEPTORS, useClass: AuthInterceptor, multi: true } ] }).catch(err=>console.error(err));