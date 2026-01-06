import { Component, EventEmitter, inject, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormControl, FormGroup, ReactiveFormsModule } from '@angular/forms';

import { NeedType } from '../../interfaces/need.interface';
import { FilterConfig, SortBy, Order } from '../../interfaces/filter.interface';

import { CupboardService } from '../../services/cupboard.service';

@Component({
  selector: 'filters',
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: 'filters.html',
  styleUrl: 'filters.css',
})
export class Filters {
  cupboardService: CupboardService = inject(CupboardService);

  @Output() filterChanged = new EventEmitter<FilterConfig>();
  @Output() reset = new EventEmitter<void>();

  readonly sortBys = Object.values(SortBy);
  readonly sortTypes = Object.values(NeedType);
  readonly sortOrders = Object.values(Order);

  filterForm = new FormGroup({
    sortBy: new FormControl<SortBy | ''>(''),
    type: new FormControl<NeedType | ''>(''),
    order: new FormControl<Order | ''>(''),
    search: new FormControl(''),
  });

  ngOnInit() {
    this.filterForm.valueChanges.subscribe((value) => {
      const filterConfig: FilterConfig = {
        sortBy: value.sortBy || '',
        type: value.type || '',
        order: value.order || Order.ASCENDING,
        search: value.search || '',
      };

      if ((value.sortBy || value.type) && !value.order) {
        this.filterForm.get('order')?.setValue(Order.ASCENDING);
      }

      this.filterChanged.emit(filterConfig);
    });
  }

  handleReset() {
    this.reset.emit();
    this.filterForm.reset({
      sortBy: '',
      type: '',
      order: '',
      search: '',
    });
  }
}
