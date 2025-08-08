import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { TrainerService } from '../services/trainer.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-editprofile',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './editprofile.component.html',
  styleUrls: ['./editprofile.component.css']
})
export class EditprofileComponent implements OnInit {
  profileForm!: FormGroup;
  userId: number = 0;
  userData: any;

  constructor(private fb: FormBuilder, private trainerService: TrainerService) {}

  ngOnInit(): void {
    const storedId = localStorage.getItem('userId');
    if (!storedId) {
      console.error('No userId found in localStorage');
      return;
    }

    this.userId = Number(storedId);
    this.trainerService.getUserById(this.userId).subscribe({
      next: user => {
        this.userData = user;
        this.profileForm = this.fb.group({
          email: [user.email],
          phoneNumber: [user.phoneNumber],
          age: [user.age]
        });
      },
      error: err => {
        console.error('Error fetching user data:', err);
      }
    });
  }

  onSave(): void {
    if (this.profileForm.valid) {
      const updatedUser = {
        ...this.userData,
        ...this.profileForm.value
      };

      this.trainerService.updateUserById(this.userId, updatedUser).subscribe({
        next: () => {
          Swal.fire({
            icon: 'success',
            title: 'Profile updated successfully'
            
          });
        },
        error: err => {
          console.error('Error updating profile:', err);
          Swal.fire({
            icon: 'error',
            title: 'Update failed'
          });
        }
      });
    }
  }
}
