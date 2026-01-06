import {
  Component,
  computed,
  EventEmitter,
  inject,
  input,
  Output,
} from '@angular/core';

import { Need } from '../../interfaces/need.interface';

import { UserService } from '../../services/user.service';

import { ProgressBar } from '../progress-bar/progress-bar.component';

@Component({
  selector: 'cart-item',
  imports: [ProgressBar],
  templateUrl: 'cart-item.html',
  styleUrl: 'cart-item.css',
})
export class CartItem {
  need = input.required<Need>();
  userService: UserService = inject(UserService);

  @Output() loadBasket = new EventEmitter<void>();

  getAmountFunded(name: string): number {
    return this.userService.getAmountFunded(name);
  }

  async removeFromCart(name: string) {
    await this.userService.removeFromCart(name);
    this.loadBasket.emit();
  }

  progress = computed(() => {
    const n = this.need();
    return (n.accumulated / n.goal) * 100;
  });
}
