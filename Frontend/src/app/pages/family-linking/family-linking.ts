import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-family-linking',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './family-linking.html',
  styleUrls: ['../shared/info-page.css']
})
export class FamilyLinkingComponent {}
