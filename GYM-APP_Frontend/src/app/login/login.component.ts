import Swal from 'sweetalert2';
import { Component, Input, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule, FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../services/auth.service';
import { CommonModule } from '@angular/common';
import { ToastrService } from 'ngx-toastr';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule, RouterLink, FormsModule],
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {
  loginForm: FormGroup;
  loading = false;
  successMessage: string | null = null;
  errorMessage: string | null = null;
  @Input() childData: string | null = null;

  constructor(
    private fb: FormBuilder,
    private authService: AuthService,
    private router: Router,
    private toastr: ToastrService
  ) {
    this.loginForm = this.fb.group({
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required]]
    });
  }

  ngOnInit(): void {}

  onSubmit(): void {
    if (this.loginForm.valid) {
      const { email, password } = this.loginForm.value;
      this.loading = true;

      this.authService.login(email, password).subscribe(
        response => {
          const token = response.token;
          const role = response.Role;
          const userId = response.userId;

          this.authService.storeToken(token);
          localStorage.setItem('role', role);
          localStorage.setItem('userId', userId);

          Swal.fire({
            icon: 'success',
            title: 'Login successful!',
            showConfirmButton: false,
            timer: 1500,
            customClass: {
              icon: 'swal2-thick-green-check'
            }
          });

          // Navigate based on role
          console.log('User role:', role);
          switch (role) {

           
            case 'ADMIN':
              this.router.navigate(['/admin-dashboard'], { replaceUrl: true });
              break;
            case 'MEMBER':
              this.router.navigate(['/member-packages'], { replaceUrl: true });
              break;
            case 'TRAINER':
              this.router.navigate(['members-under-trainer'], { replaceUrl: true });
              break;
            default:
              this.router.navigate(['/navbar'], { replaceUrl: true });
              break;
          }
        },
        error => {
          this.loading = false;
          console.error('Login failed', error);
          Swal.fire({
            icon: 'error',
            title: 'Login Failed',
            text: 'Invalid username or password. Please try again.'
          });
        }
      );
    } else {
      Swal.fire({
        icon: 'warning',
        title: 'Form Incomplete',
        text: 'Please fill in all required fields correctly.'
      });
    }
  }
}
