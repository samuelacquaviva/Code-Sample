import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';

import { Need } from '../../interfaces/need.interface';
import { FilterConfig, Order, SortBy } from '../../interfaces/filter.interface';

import { UserService } from '../../services/user.service';
import { CupboardService } from '../../services/cupboard.service';

import { NeedCard } from '../../components/need-card/need-card.component';
import { AdminNeedCard } from '../../components/admin-need-card/admin-need-card.component';
import { Filters } from '../../components/filter/filters.component';
import { HelperNeedCard } from '../../components/helper-need-card/helper-need-card.component';
import { AdminBar } from '../../components/admin-bar/admin-bar.component';

@Component({
  selector: 'browse-page',
  imports: [CommonModule, NeedCard, AdminNeedCard, Filters, HelperNeedCard, AdminBar],
  templateUrl: './browse.html',
  styleUrl: './browse.css',
})
export class Browse {
  cupboard: Need[] = [];

  cupboardService: CupboardService = inject(CupboardService);
  userService: UserService = inject(UserService);

  isAdmin: boolean = false;
  modified: boolean = false;

  constructor() {
    this.isAdmin = this.userService.isAdmin();
    this.loadCupboard();
  }

  async loadCupboard() {
    this.cupboardService.getCupboard().then((cupboard: Need[]) => {
      this.cupboard = cupboard;
    });
  }

  async applyFilter(filterConfig: FilterConfig) {
    await this.cupboardService
      .searchNeeds(filterConfig.search)
      .then((cupboard: Need[]) => (this.cupboard = cupboard));

    const sortBy = filterConfig.sortBy;
    const order = filterConfig.order;

    if (sortBy && order) {
      this.cupboard.sort((a, b) => {
        let needA: string | number;
        let needB: string | number;

        switch (sortBy) {
          case SortBy.ALPHABETICAL:
            needA = a.name;
            needB = b.name;
            break;
          case SortBy.RAISED:
            needA = a.accumulated;
            needB = b.accumulated;
            break;
          case SortBy.GOAL:
            needA = a.goal;
            needB = b.goal;
            break;
          default:
            return 0;
        }

        if (order == Order.ASCENDING)
          return needA < needB ? -1 : needA > needB ? 1 : 0;
        else 
          return needA > needB ? -1 : needA < needB ? 1 : 0;
      });
    }

    if (filterConfig.type)
      this.cupboard = this.cupboard.filter((need) => {
        return need.type === filterConfig.type;
      });
  }
}
