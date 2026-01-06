import { Component, computed, inject, input } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Need } from '../../interfaces/need.interface';
import { ProgressBar } from '../progress-bar/progress-bar.component';

@Component({
  selector: 'need-card',
  imports: [CommonModule, ProgressBar],
  templateUrl: './need-card.html',
  styleUrl: './need-card.css',
})
export class NeedCard {
  need = input.required<Need>();

  progress = computed(() => {
    const n = this.need();
    return (n.accumulated / n.goal) * 100;
  });
}
