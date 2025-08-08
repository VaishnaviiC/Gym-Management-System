import { Component, OnInit } from '@angular/core';
import { ToastrService } from 'ngx-toastr';
import { TrainerService } from '../services/trainer.service';
import { WorkoutService } from '../services/workout.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { UserTrainer } from '../models/usertrainer';
import { Router, RouterModule } from '@angular/router';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-members-under-trainer',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './members-under-trainer.component.html',
  styleUrl: './members-under-trainer.component.css'
})
export class MembersUnderTrainerComponent implements OnInit {

  users: UserTrainer[] = [];

  constructor(
    private trainerService: TrainerService,
    private workoutService: WorkoutService,
    private toaster: ToastrService,
    private router: Router,
  ) {}

  ngOnInit(): void {
    this.getMembersUnderTrainer();
  }

  getMembersUnderTrainer(): void {
    const trainerId = localStorage.getItem('userId');
    if (trainerId) {
      this.trainerService.getMembersUnderTrainer(Number(trainerId)).subscribe({
        next: (data) => {
          this.users = data;
          this.toaster.success('Members under trainer retrieved successfully');
          this.checkWorkoutStatusForUsers();
        },
        error: (err) => {
          this.toaster.error('Failed to load members under trainer');
          console.error('Error fetching members:', err);
        }
      });
    } else {
      this.toaster.error('No trainer ID found in local storage');
    }
  }

  checkWorkoutStatusForUsers(): void {
    this.users.forEach(user => {
      this.workoutService.getWorkoutByUserId(user.userId).subscribe({
        next: () => {
          user.hasWorkout = true;
        },
        error: () => {
          user.hasWorkout = false;
        }
      });
    });
  }
  
  
  deleteWorkout(userId: number): void {
    Swal.fire({
      title: 'Are you sure?',
      text: 'Do you really want to delete this workout?',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Yes, delete it',
      cancelButtonText: 'Cancel'
    }).then(result => {
      if (result.isConfirmed) {
        this.workoutService.deleteWorkout(userId).subscribe({
          next: () => {
            const user = this.users.find(u => u.userId === userId);
            if (user) user.hasWorkout = false;
            this.toaster.success('Workout deleted successfully');
          },
          error: () => this.toaster.error('Failed to delete workout')
        });
      }
    });
  }
}
