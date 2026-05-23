import { Component, signal } from '@angular/core';

@Component({
  selector: 'app-contact',
  standalone: true,
  imports: [],
  templateUrl: './contact.html',
  styleUrl: './contact.css'
})
export class ContactComponent {
  name = signal('');
  email = signal('');
  message = signal('');

  submitting = signal(false);
  submitted = signal(false);

  // FAQ accordion state
  openFaq = signal<number | null>(null);

  updateField(field: 'name' | 'email' | 'message', event: Event) {
    const value = (event.target as HTMLInputElement | HTMLTextAreaElement).value;
    if (field === 'name') this.name.set(value);
    if (field === 'email') this.email.set(value);
    if (field === 'message') this.message.set(value);
  }

  toggleFaq(index: number) {
    this.openFaq.update(current => current === index ? null : index);
  }

  onSubmit(event: Event) {
    event.preventDefault();
    if (!this.name() || !this.email() || !this.message()) {
      alert('Please fill in all fields.');
      return;
    }

    this.submitting.set(true);

    fetch('https://formsubmit.co/ajax/yadhuc700@gmail.com', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'Accept': 'application/json'
      },
      body: JSON.stringify({
        name: this.name(),
        email: this.email(),
        message: this.message(),
        _subject: `New TuitBox Contact Message from ${this.name()}`
      })
    })
    .then(response => {
      if (response.ok) {
        return response.json();
      }
      throw new Error('Failed to send message');
    })
    .then(data => {
      this.submitting.set(false);
      this.submitted.set(true);
      this.name.set('');
      this.email.set('');
      this.message.set('');
    })
    .catch(error => {
      console.error('Error sending message:', error);
      alert('There was a problem sending your message. Please try again.');
      this.submitting.set(false);
    });
  }

  clearSuccess() {
    this.submitted.set(false);
  }
}
