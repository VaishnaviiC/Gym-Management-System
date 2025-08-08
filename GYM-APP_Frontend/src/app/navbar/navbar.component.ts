import { Component, OnInit, signal, OnDestroy } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule, NgIf } from '@angular/common';
import { RouterLink, RouterOutlet, RouterModule } from '@angular/router';
import Swal from 'sweetalert2';
import { AuthService } from '../services/auth.service';
import { MenuItem } from 'primeng/api';
import { MenuModule } from 'primeng/menu';
import { ToastModule } from 'primeng/toast';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [
    RouterOutlet,
    RouterLink,
    CommonModule,
    MenuModule,
    ToastModule,
    NgIf,
    RouterModule
  ],
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css']
})
export class NavbarComponent implements OnInit, OnDestroy {
  items: MenuItem[] | undefined;
  title = 'gym';
  isLoggedIn = false;
  username: string | null = null;
  role: string | null = null;

  // ✅ Use signal for dropdown state
  dropdownOpen = signal(false);

  constructor(private authService: AuthService, private router: Router) {}

  ngOnInit(): void {
    this.checkLoginStatus();
    this.router.events.subscribe(() => this.checkLoginStatus());
    window.addEventListener('storage', () => this.checkLoginStatus());
    // Use a persistent reference for the outside click handler
    this._boundHandleOutsideClick = this.handleOutsideClick.bind(this);
    document.addEventListener('click', this._boundHandleOutsideClick);
  }

  ngOnDestroy(): void {
    window.removeEventListener('storage', () => this.checkLoginStatus());
    if (this._boundHandleOutsideClick) {
      document.removeEventListener('click', this._boundHandleOutsideClick);
    }
  }

  private _boundHandleOutsideClick: any;

  toggleDropdown(event: Event): void {
    event.preventDefault();
    event.stopPropagation();
    this.dropdownOpen.update(value => !value);
  }

  handleOutsideClick(event: MouseEvent): void {
    const dropdown = document.querySelector('.dropdown');
    if (dropdown && !dropdown.contains(event.target as Node)) {
      this.dropdownOpen.set(false);
    }
  }

  checkLoginStatus(): void {
    this.isLoggedIn = this.authService.isAuthenticated();
    this.username = localStorage.getItem('username');
    this.role = localStorage.getItem('role');
    // Force Angular to update view
    setTimeout(() => {}, 0);
    console.log('Role:', this.role);
  }

  logout(): void {
    Swal.fire({
      title: 'Are you sure?',
      text: 'You will be logged out.',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Yes, logout',
      cancelButtonText: 'Cancel'
    }).then(result => {
      if (result.isConfirmed) {
        this.authService.logout();
        this.isLoggedIn = false;
        localStorage.setItem('userId', '');
        this.role = null;
        this.router.navigate(['/login']);
      }
    });
  }

  showAboutUs(event: Event): void {
    event.preventDefault();
    Swal.fire({
      icon: 'info',
      title: 'About Us',
      html: `
        <b>Welcome to CULT FIT!</b><br><br>
        <b>Established:</b> 2022<br>
        <b>Location:</b> THANE, MUMBAI<br><br>
        Our platform helps you manage memberships, trainers, packages, and more with ease.<br>
        <ul style="text-align:left;">
          <li>Track your fitness journey</li>
          
          <li>Explore packages and offers</li>
          <li>Modern, user-friendly experience</li>
        </ul>
        <b>Thank you for choosing us!</b>
      `,
      confirmButtonColor: '#3085d6',
      customClass: {
        popup: 'aboutus-swal'
      }
    });
  }

  showContact(event: Event): void {
    event.preventDefault();
    Swal.fire({
      icon: 'info',
      title: 'Contact Us',
      html: `
        <b>Contact CULT FIT</b><br><br>
        <b>Phone 1:</b> <a href="tel:+919876543210" style="color:#e6b800;">+91 98765 43210</a><br>
        <b>Phone 2:</b> <a href="tel:+919812345678" style="color:#e6b800;">+91 98123 45678</a><br>
        <b>Email:</b> <a href="mailto:info@cultfit.com" style="color:#e6b800;">info@cultfit.com</a><br>
        <b>Location:</b> THANE, MUMBAI<br><br>
        <b>We are here to help you with your fitness journey!</b>
      `,
      confirmButtonColor: '#3085d6',
      customClass: {
        popup: 'aboutus-swal'
      }
    });
  }
}
