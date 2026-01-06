import {
  Component,
  EventEmitter,
  inject,
  input,
  Output,
  ViewChild,
} from '@angular/core';
import { CommonModule } from '@angular/common';

import { CupboardService } from '../../services/cupboard.service';

import { Modal } from '../modal/modal.component';
import { Need } from '../../interfaces/need.interface';

@Component({
  selector: 'delete-need',
  imports: [CommonModule, Modal],
  templateUrl: 'delete-need.html',
  styleUrl: 'delete-need.css',
})
export class DeleteNeed {
  need = input.required<Need>();
  cupboardService: CupboardService = inject(CupboardService);

  @ViewChild('deleteNeedModal') deleteNeedModal!: Modal;
  @Output() reloadNeeds = new EventEmitter<void>();

  async handleDeleteNeed(name: string) {
    await this.cupboardService.deleteNeed(name);
    this.reloadNeeds.emit();
  }
}
