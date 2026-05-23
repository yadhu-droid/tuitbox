import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-parent-dashboard',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './parent-dashboard.html',
  styleUrls: ['../shared/info-page.css']
})
export class ParentDashboardComponent {}
