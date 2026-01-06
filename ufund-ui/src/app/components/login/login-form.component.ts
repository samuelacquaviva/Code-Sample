import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { FormControl, ReactiveFormsModule, Validators } from '@angular/forms';

import { User } from '../../interfaces/user.interface';

import { UserService } from '../../services/user.service';

@Component({
  selector: 'login-form',
  imports: [CommonModule, RouterLink, ReactiveFormsModule],
  templateUrl: 'login-form.html',
  styleUrl: 'login-form.css',
  standalone: true,
})
export class LoginForm {
  REDIRECTION_PATH: string = '/browse';
  UFUND_MANAGER_RESERVED_NAME: string = 'admin';

  router: Router = inject(Router);
  userService: UserService = inject(UserService);

  usernameControl = new FormControl('', Validators.required);
  userFound: Boolean = false;
  userAlreadyExists: Boolean = false;

  // set false when input changes to hide error message
  ngOnInit() {
    this.usernameControl.valueChanges.subscribe(() => {
      this.userFound = false;
      this.userAlreadyExists = false;
    });
  }

  async getUser(username: string) {
    this.usernameControl.markAsTouched();

    if (!this.usernameControl.valid) return;
    const user = await this.userService.getUser(username);
    if (user == null) {
      this.userFound = true;
      return;
    }
    this.loginAndRedirect(user);
  }

  async createUser(username: string) {
    this.usernameControl.markAllAsTouched();
    if (!this.usernameControl.valid) return;

    const user = await this.userService.createUser(username);
    if (user == null) {
      this.userAlreadyExists = true;
      return;
    }

    this.loginAndRedirect(user);
  }

  loginAndRedirect(user: User) {
    if (user.username == this.UFUND_MANAGER_RESERVED_NAME)
      this.userService.setAdmin();
    else this.userService.setUser(user);

    this.router.navigate([this.REDIRECTION_PATH]);
  }
}
