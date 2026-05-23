import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-fee-payments',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './fee-payments.html',
  styleUrls: ['../shared/info-page.css']
})
export class FeePaymentsComponent {}
