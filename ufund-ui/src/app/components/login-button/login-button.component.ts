import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

import { UserService } from '../../services/user.service';

@Component({
  selector: 'login-button',
  imports: [CommonModule, RouterLink],
  templateUrl: 'login-button.html',
  styleUrl: 'login-button.css',
})
export class LoginButton {
  userService: UserService = inject(UserService);
  currentUserName: string | undefined;

  constructor() {
    if (this.userService.isAdmin()) 
      this.currentUserName = 'admin';
    else 
      this.currentUserName = this.userService.getLoggedInUser()?.username;
  }
}
