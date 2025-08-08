import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import {
  ReactiveFormsModule,
  FormBuilder,
  FormGroup,
  Validators,
  AbstractControl,
  ValidatorFn,
  ValidationErrors,
  Validator
} from '@angular/forms';
import { RegistrationService } from '../services/registration.service';
import { Router } from '@angular/router';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-singup',
  standalone: true,
  imports: [CommonModule, RouterLink, ReactiveFormsModule],
  templateUrl: './singup.component.html',
  styleUrls: ['./singup.component.css']
})
export class SingupComponent implements OnInit {

  registerForm!: FormGroup;
  isSubmitting = false;

  constructor(
    private fb: FormBuilder,
    private registrationService: RegistrationService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.initializeForm();
  }

  initializeForm(): void {
    this.registerForm = this.fb.group({
      username: ['', [Validators.required, Validators.pattern('^[a-zA-Z]+$')]],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [
        Validators.required,
        Validators.minLength(10),
        (control: AbstractControl) => {
          const value = control.value || '';
          if (!value) return null;
          const uppercase = (value.match(/[A-Z]/g) || []).length;
          const lowercase = (value.match(/[a-z]/g) || []).length;
          const numbers = (value.match(/[0-9]/g) || []).length;
          const special = (value.match(/[!@#$%^&*()_+\-=[\]{};':"\\|,.<>/?]/g) || []).length;
          if (uppercase < 1 || lowercase < 2 || numbers < 2 || special < 2) {
            return { passwordComplexity: true };
          }
          return null;
        }
      ]],
      confirmPassword: ['', Validators.required],
      gender: ['', Validators.required],
      age: ['', [Validators.required, Validators.min(18), Validators.max(100)]],
      phoneNumber: ['', [Validators.required, Validators.pattern('^[6-9][0-9]{9}$')]],
      role: ['', Validators.required]
    }, { validators: this.passwordMatchValidator });
  }

  passwordMatchValidator: ValidatorFn = (group: AbstractControl): ValidationErrors | null => {
    const password = group.get('password')?.value;
    const confirmPassword = group.get('confirmPassword')?.value;
    return password === confirmPassword ? null : { passwordMismatch: true };
  };

  onSubmit(): void {

    if (this.registerForm.invalid) {
      Swal.fire({
        icon: 'warning',
        title: 'Form Invalid',
        text: 'Please fill all required fields correctly.',
        confirmButtonColor: '#d33',
      });
      return;
    }

    this.isSubmitting = true;
    const user = this.registerForm.value;

    this.registrationService.register(user).subscribe({
      next: () => {
        Swal.fire({
          icon: 'success',
          title: 'Success',
          text: 'Registration successful!',
        // confirmButtonColor: '#3085d6',
        }).then(() => {
          this.router.navigate(['/login']);
        });
        this.registerForm.reset();
      },
      error: (err: any) => {
        Swal.fire({
          icon: 'error',
          title: 'Error',
          text: 'Registration failed. Please try again.',
        // confirmButtonColor: '#d33',
        });
        console.error(err);
        this.registerForm.reset();
      },
      complete: () => {
        this.isSubmitting = false;
      }
    });
  }
}
