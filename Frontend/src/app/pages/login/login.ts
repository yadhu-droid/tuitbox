import { Component, signal } from '@angular/core';
import { Router, RouterLink } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class LoginComponent {
  activeTab = signal<'login' | 'register'>('login');

  // Input Fields
  name = signal('');
  email = signal('');
  password = signal('');
  familyCode = signal(''); // Optional, allows parent linking on registration

  // Status indicators
  submitting = signal(false);
  errorMessage = signal<string | null>(null);
  successMessage = signal<string | null>(null);

  constructor(private router: Router) {}

  switchTab(tab: 'login' | 'register') {
    this.activeTab.set(tab);
    this.errorMessage.set(null);
    this.successMessage.set(null);
  }

  updateField(field: 'name' | 'email' | 'password' | 'familyCode', event: Event) {
    const value = (event.target as HTMLInputElement).value;
    if (field === 'name') this.name.set(value);
    if (field === 'email') this.email.set(value);
    if (field === 'password') this.password.set(value);
    if (field === 'familyCode') this.familyCode.set(value);
  }

  private scrollToTop() {
    if (typeof window !== 'undefined') {
      window.scrollTo({ top: 0, behavior: 'smooth' });
    }
  }

  onSubmit(event: Event) {
    event.preventDefault();
    this.errorMessage.set(null);
    this.successMessage.set(null);

    const isLogin = this.activeTab() === 'login';

    // Simple validations
    if (isLogin) {
      if (!this.email() || !this.password()) {
        this.errorMessage.set('Please enter both email and password.');
        this.scrollToTop();
        return;
      }
    } else {
      if (!this.name() || !this.email() || !this.password()) {
        this.errorMessage.set('Please fill out all required fields.');
        this.scrollToTop();
        return;
      }
    }

    this.submitting.set(true);

    const url = isLogin 
      ? 'http://localhost:8080/api/auth/login' 
      : 'http://localhost:8080/api/auth/register';

    const payload = isLogin 
      ? { email: this.email(), password: this.password() }
      : { 
          name: this.name(), 
          email: this.email(), 
          password: this.password(), 
          role: 'PARENT',
          familyCode: this.familyCode() ? this.familyCode().trim() : null
        };

    fetch(url, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
        'Accept': 'application/json'
      },
      body: JSON.stringify(payload)
    })
    .then(async response => {
      const data = await response.json();
      if (!response.ok) {
        throw new Error(data.message || 'Authentication failed');
      }
      return data;
    })
    .then(data => {
      this.submitting.set(false);
      this.successMessage.set(isLogin ? 'Login successful! Redirecting...' : 'Registration successful! Auto-logging you in...');
      this.scrollToTop();

      // Save user session in localStorage
      localStorage.setItem('tuitbox_session', JSON.stringify({
        userId: data.userId,
        roleId: data.roleId,
        email: data.email,
        name: data.name,
        role: data.role,
        linkedStudents: data.linkedStudents || []
      }));

      // Reset fields
      this.name.set('');
      this.email.set('');
      this.password.set('');
      this.familyCode.set('');

      // Redirect to parent dashboard after 1.5 seconds
      setTimeout(() => {
        this.router.navigate(['/parent-dashboard']);
      }, 1500);
    })
    .catch(err => {
      this.submitting.set(false);
      this.errorMessage.set(err.message || 'An error occurred. Please try again.');
      this.scrollToTop();
    });
  }
}
