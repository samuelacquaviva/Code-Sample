import { CommonModule } from '@angular/common';
import {
  Component,
  EventEmitter,
  inject,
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
import { NeedType } from '../../interfaces/need.interface';

@Component({
  selector: 'create-need',
  imports: [CommonModule, Modal, ReactiveFormsModule],
  templateUrl: 'create-need.html',
  styleUrls: ['create-need.css'],
})
export class CreateNeed {
  cupboardService: CupboardService = inject(CupboardService);
  needNameTaken: boolean = false;

  readonly needTypes = Object.values(NeedType);

  @ViewChild('createNeedModal') createNeedModal!: Modal;
  @Output() reloadNeeds = new EventEmitter<void>();

  ngOnInit() {
    this.createNeedForm.get('name')?.valueChanges.subscribe(() => {
      this.needNameTaken = false;
    });
  }

  createNeedForm = new FormGroup({
    name: new FormControl('', Validators.required),
    type: new FormControl('', Validators.required),
    accumulated: new FormControl('', [
      Validators.required,
      Validators.pattern('^\\d+(\\.\\d{1,2})?$'),
    ]),
    goal: new FormControl('', [
      Validators.required,
      Validators.pattern('^\\d+(\\.\\d{1,2})?$'),
    ]),
  });

  async handelCreateNeed(
    name: string,
    type: string,
    accumulated: number,
    goal: number
  ) {
    const response = await this.cupboardService.createNeed(
      name,
      type,
      accumulated,
      goal
    );

    if (response === 409) {
      this.needNameTaken = true;
    } else {
      this.createNeedForm.reset({
        name: '',
        type: '',
        accumulated: '',
        goal: '',
      });
      this.createNeedModal.toggleModal();
      this.reloadNeeds.emit();
    }
  }
}
