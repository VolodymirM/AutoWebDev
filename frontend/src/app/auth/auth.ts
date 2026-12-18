import { Injectable, signal } from '@angular/core';

@Injectable({ providedIn: 'root' })
export class AuthService {
  readonly loggedIn = signal(false);
  readonly token = signal<string | null>(null);

  login(token: string) {
    this.token.set(token);
    this.loggedIn.set(true);
  }

  logout() {
    this.token.set(null);
    this.loggedIn.set(false);
  }
}
