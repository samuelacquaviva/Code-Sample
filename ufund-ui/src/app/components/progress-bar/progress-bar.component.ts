import { Component, input } from "@angular/core";

@Component({
  selector: 'progress-bar',
  templateUrl: 'progress-bar.html',
  styleUrl: 'progress-bar.css'
})
export class ProgressBar {
  accumulated = input.required<number>();
  goal = input<number>();
  progress = input.required<number>();
}