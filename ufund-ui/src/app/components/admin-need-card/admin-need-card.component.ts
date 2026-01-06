import { Component, EventEmitter, input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Need } from '../../interfaces/need.interface';
import { NeedCard } from '../need-card/need-card.component';
import { EditNeed } from '../edit-need/edit-need.component';
import { DeleteNeed } from '../delete-need/delete-need.component';

@Component({
  selector: 'admin-need-card',
  imports: [CommonModule, NeedCard, EditNeed, DeleteNeed],
  templateUrl: 'admin-need-card.html',
  styleUrl: 'admin-need-card.css',
})
export class AdminNeedCard {
  need = input.required<Need>();

  @Output() reloadNeeds = new EventEmitter<void>();

  handleReload() {
    this.reloadNeeds.emit();
  }
}
