import { Component, inject } from '@angular/core';
import { AuthService } from '../auth/auth';

@Component({
  imports: [],
  selector: 'app-login',
  styleUrl: './login.scss',
  templateUrl: './login.html',
})
export class Login {
  private readonly authService: AuthService = inject(AuthService);

  onLoginSuccess() {
    this.authService.login('dummy-token'); // TODO: change this to use the actual token when available
  }
}
