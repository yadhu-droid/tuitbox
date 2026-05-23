import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-attendance-alerts',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './attendance-alerts.html',
  styleUrls: ['../shared/info-page.css']
})
export class AttendanceAlertsComponent {}
