import { CommonModule } from '@angular/common';
import {
  Component,
  EventEmitter,
  inject,
  input,
  Output,
  ViewChild,
} from '@angular/core';
import {
  FormControl,
  FormGroup,
  ReactiveFormsModule,
  Validators,
} from '@angular/forms';

import { CupboardService } from '../../services/cupboard.service';

import { Modal } from '../modal/modal.component';
import { Need, NeedType } from '../../interfaces/need.interface';

@Component({
  selector: 'edit-need',
  imports: [CommonModule, Modal, ReactiveFormsModule],
  templateUrl: 'edit-need.html',
  styleUrls: ['edit-need.css'],
})
export class EditNeed {
  need = input.required<Need>();
  cupboardService: CupboardService = inject(CupboardService);
  updateNeedForm!: FormGroup;

  @Output() reloadNeeds = new EventEmitter<void>();
  @ViewChild('editNeedModal') editNeedModal!: Modal;

  readonly needTypes = Object.values(NeedType);

  ngOnInit() {
    this.updateNeedForm = new FormGroup({
      type: new FormControl(this.need().type, Validators.required),
      accumulated: new FormControl(this.need().accumulated, [
        Validators.required,
        Validators.pattern('^\\d+(\\.\\d{1,2})?$'),
      ]),
      goal: new FormControl(this.need().goal, [
        Validators.required,
        Validators.pattern('^\\d+(\\.\\d{1,2})?$'),
      ]),
    });
  }

  async handleUpdateNeed(
    name: string,
    type: string,
    accumulated: number,
    goal: number
  ) {
    await this.cupboardService.updateNeed(name, type, accumulated, goal);
    this.reloadNeeds.emit();
    this.editNeedModal.toggleModal();
  }
}
