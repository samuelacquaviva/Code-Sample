import { CommonModule } from '@angular/common';
import { Component, input } from '@angular/core';

@Component({
  selector: 'modal',
  imports: [CommonModule],
  templateUrl: 'modal.html',
  styleUrl: 'modal.css',
})
export class Modal {
  isModalOpen: Boolean = false;

  modalTitle = input<string>();

  toggleModal() {
    this.isModalOpen = !this.isModalOpen;
  }
}
