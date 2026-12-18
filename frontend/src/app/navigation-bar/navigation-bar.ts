import { Component, inject } from '@angular/core';
import { RouterLink } from '@angular/router';
import { AuthService } from '../auth/auth';

@Component({
  imports: [RouterLink],
  selector: 'app-navigation-bar',
  styleUrl: './navigation-bar.scss',
  templateUrl: './navigation-bar.html',
})
export class NavigationBar {
  private readonly authService: AuthService = inject(AuthService);
  readonly loggedIn: boolean = this.authService.loggedIn(); 

  logout() {
    this.authService.logout();
  }
}
