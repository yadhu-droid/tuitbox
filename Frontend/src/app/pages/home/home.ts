import { Component, signal } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './home.html',
  styleUrl: './home.css'
})
export class HomeComponent {
  activeTestimonial = signal(0);

  testimonials = [
    {
      quote: "I used to text my son's tutor every week asking about progress. Now I just open TuitBox and everything is right there — attendance, grades, homework. It's a lifesaver.",
      name: 'Priya Sharma',
      role: 'Mother of 2',
      initials: 'PS'
    },
    {
      quote: "My daughter told me she attended class, but TuitBox showed she was marked absent. That one alert was worth everything. I finally have visibility.",
      name: 'David Chen',
      role: 'Father',
      initials: 'DC'
    },
    {
      quote: "I love seeing the grade trend charts. When my son's math scores dipped, I could talk to the tutor immediately instead of finding out during exams.",
      name: 'Fatima Al-Rashid',
      role: 'Mother of 3',
      initials: 'FA'
    }
  ];

  nextTestimonial() {
    this.activeTestimonial.update(i => (i + 1) % this.testimonials.length);
  }

  prevTestimonial() {
    this.activeTestimonial.update(i => (i - 1 + this.testimonials.length) % this.testimonials.length);
  }
}
