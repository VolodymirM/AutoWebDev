import { HttpErrorResponse } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../auth/auth';
import { Connection } from '../connection/connection';

@Component({
  imports: [FormsModule],
  selector: 'app-login',
  styleUrl: './login.scss',
  templateUrl: './login.html',
})
export class Login {
  private readonly authService = inject(AuthService);
  private readonly connection = inject(Connection);
  private readonly router = inject(Router);

  username = '';
  password = '';
  readonly error = signal<string | null>(null);
  readonly pending = signal(false);

  onLogin(): void {
    this.error.set(null);
    this.pending.set(true);

    this.connection.postLogin({
      username: this.username,
      password: this.password,
    }).subscribe({
      next: response => {
        if (!response.token) {
          this.error.set('The backend returned an invalid login response.');
          this.pending.set(false);
          return;
        }

        this.authService.login(response.token);
        void this.router.navigateByUrl('/chat');
      },
      error: (error: HttpErrorResponse) => {
        console.error('Login request failed', error);
        this.error.set(
          error.status === 401
            ? 'Incorrect username or password.'
            : 'Could not log in. Check that the backend is running and try again.',
        );
        this.pending.set(false);
      },
    });
  }
}
