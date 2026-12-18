import { Component, inject } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../auth/auth';

@Component({
  imports: [RouterLink],
  selector: 'app-navigation-bar',
  styleUrl: './navigation-bar.scss',
  templateUrl: './navigation-bar.html',
})
export class NavigationBar {
  private readonly authService: AuthService = inject(AuthService);
  private readonly router = inject(Router);
  readonly loggedIn = this.authService.loggedIn;

  logout(): void {
    this.authService.logout();
    void this.router.navigateByUrl('/');
  }
}
