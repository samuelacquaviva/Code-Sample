import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

import { Need } from '../../interfaces/need.interface';

import { UserService } from '../../services/user.service';
import { CupboardService } from '../../services/cupboard.service';

import { CartItem } from '../../components/cart-item/cart-item.component';

@Component({
  selector: 'app-checkout',
  imports: [CommonModule, CartItem],
  templateUrl: './checkout.html',
  styleUrl: './checkout.css',
})
export class Checkout { 
  basket: Need[] = [];
  cupboardService: CupboardService = inject(CupboardService);
  userService: UserService = inject(UserService);
  router: Router = inject(Router);

  ngOnInit() {
    if (!this.userService.isLoggedIn() || this.userService.isAdmin()) {
      this.router.navigate(['/browse']);
    }
  }

  constructor() {
    this.loadBasket();
  }

  async loadBasket() {
    const user = this.userService.getLoggedInUser();
    const fundingBasket = user?.fundingBasket;
    const needNames: String[] = [];
    if (fundingBasket != null) {
      Object.keys(fundingBasket).forEach((key, index) => {
        needNames[index] = key;
      });
    }

    await this.cupboardService
      .validateBasket(needNames)
      .then((basket: Need[]) => {
        this.basket = basket;
      });
  }

  async checkout() {
    await this.userService.checkout(this.basket);
    await this.loadBasket();
  }
}
