import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-family-policy',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './family-policy.html',
  styleUrls: ['../shared/info-page.css']
})
export class FamilyPolicyComponent {}
