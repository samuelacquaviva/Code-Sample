import { Component, inject } from '@angular/core';
import { NavigationEnd, Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';

import { UserService } from '../../services/user.service';

import { LoginButton } from '../login-button/login-button.component';

@Component({
  selector: 'navbar',
  imports: [RouterLink, CommonModule, LoginButton],
  templateUrl: 'navbar.html',
  styleUrl: 'navbar.css',
})
export class Navbar {
  userService: UserService = inject(UserService);
  hideNavbar: Boolean = false;

  constructor(router: Router) {
    router.events.subscribe((event) => {
      if (event instanceof NavigationEnd) {
        const currentPath = event.urlAfterRedirects;
        this.hideNavbar = currentPath === '/';
      }
    });
  }

}
