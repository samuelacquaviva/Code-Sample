import { Component, EventEmitter, Output } from '@angular/core';

import { CreateNeed } from '../create-need/create-need.component';
import { LoginButton } from '../login-button/login-button.component';

@Component({
  selector: 'admin-bar',
  imports: [CreateNeed, LoginButton],
  templateUrl: 'admin-bar.html',
  styleUrls: ['admin-bar.css'],
})
export class AdminBar {
  @Output() reloadNeeds = new EventEmitter<void>();

  handleReload() {
    this.reloadNeeds.emit();
  }
}
