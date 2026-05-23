import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-grade-tracking',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './grade-tracking.html',
  styleUrls: ['../shared/info-page.css']
})
export class GradeTrackingComponent {}
