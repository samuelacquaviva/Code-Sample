import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';

import { LoginForm } from '../../components/login/login-form.component';
import { Router } from '@angular/router';
import { UserService } from '../../services/user.service';

@Component({
  selector: 'app-home',
  imports: [CommonModule, LoginForm],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class Home {
  router: Router = inject(Router);
  userService: UserService = inject(UserService);

  ngOnInit() {
    if (this.userService.isLoggedIn()) {
      this.router.navigate(['/browse']);
    }
  }
}
