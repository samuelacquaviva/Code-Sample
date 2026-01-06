import { Component, inject, input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Need } from '../../interfaces/need.interface';
import { NeedCard } from '../need-card/need-card.component';

import { UserService } from '../../services/user.service';

@Component({
  selector: 'helper-need-card',
  imports: [CommonModule, NeedCard],
  templateUrl: 'helper-need-card.html',
  styleUrl: 'helper-need-card.css',
})
export class HelperNeedCard {
  need = input.required<Need>();
  userService: UserService = inject(UserService);
  needName: string = '';

  isInCart(name: string): boolean {
    return this.userService.isInCart(name);
  }

  getAmountFunded(name: string): number {
    return this.userService.getAmountFunded(name);
  }

  async removeFromCart(name: string) {
    this.userService.removeFromCart(name);
  }

  async addToCart(name: string, amount: string) {
    const value = parseFloat(amount);
    if (Number.isNaN(value) || value <= 0) {
      return;
    }
    this.userService.addToCart(name, value);
  }
}
