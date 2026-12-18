import { HttpErrorResponse } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { Connection } from '../connection/connection';

@Component({
  imports: [FormsModule],
  selector: 'app-signup',
  styleUrl: './signup.scss',
  templateUrl: './signup.html',
})
export class Signup {
  private readonly connection = inject(Connection);
  private readonly router = inject(Router);

  username = '';
  password = '';
  readonly error = signal<string | null>(null);
  readonly pending = signal(false);

  onSignup(): void {
    this.error.set(null);
    this.pending.set(true);

    this.connection.postRegistration({
      username: this.username,
      password: this.password,
    }).subscribe({
      next: () => {
        void this.router.navigateByUrl('/login');
      },
      error: (error: HttpErrorResponse) => {
        console.error('Registration request failed', error);
        this.error.set(
          error.status === 409
            ? 'That username is already taken.'
            : 'Could not create the account. Check that the backend is running and try again.',
        );
        this.pending.set(false);
      },
    });
  }
}
