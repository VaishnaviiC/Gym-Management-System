import { Component, OnInit } from '@angular/core';
import { Workout } from '../models/workout';
import { WorkoutService } from '../services/workout.service';
import { ToastrService } from 'ngx-toastr';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';

@Component({
  selector: 'app-workout',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './workout.component.html',
  styleUrl: './workout.component.css'
})
export class WorkoutComponent implements OnInit {
  workout: Workout = {
    id: 0,
    userId: 0,
    primaryGoal: '',
    targetWeight: 0,
    startDate: '',
    endDate: '',
    workoutFrequency: '',
    durationPerSession: '',
    exerciseRoutine: {},
    mealPlan: {}
  };

  hasWorkout: boolean = false;
  isLoading: boolean = true;
  isEditing: boolean = false;

  today = new Date();
  tomorrow = new Date(new Date().setDate(this.today.getDate() + 1)).toISOString().split('T')[0];
  workoutDays: string[] = [];

  constructor(
    private workoutService: WorkoutService,
    private toaster: ToastrService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    const userIdFromRoute = this.route.snapshot.paramMap.get('userId');
    if (userIdFromRoute) {
      this.workout.userId = +userIdFromRoute;
      this.fetchWorkout(this.workout.userId);
    }
  }

  fetchWorkout(userId: number): void {
    this.workoutService.getWorkoutByUserId(userId).subscribe({
      next: (data) => {
        this.workout = data;
        this.hasWorkout = true;
        this.isLoading = false;
        this.generateWorkoutDays();
      },
      error: () => {
        this.hasWorkout = false;
        this.isLoading = false;
      }
    });
  }

  generateWorkoutDays(): void {
    const match = this.workout.workoutFrequency.match(/^(\d+)/);
    const frequency = match ? parseInt(match[1], 10) : 0;
    const allDays = ['Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday'];
    this.workoutDays = allDays.slice(0, frequency);

    this.workoutDays.forEach(day => {
      if (!this.workout.exerciseRoutine[day]) {
        this.workout.exerciseRoutine[day] = '';
      }
      if (!this.workout.mealPlan[day]) {
        this.workout.mealPlan[day] = '';
      }
    });
  }

  getMinEndDate(): string {
    //if (!this.workout.startDate) return this.tomorrow;
    const start = new Date(this.workout.startDate);
    start.setDate(start.getDate() + 1);
    return start.toISOString().split('T')[0];
  }

  createWorkout(): void {
    if (!this.validateWorkout()) return;

    this.workoutService.createWorkout(this.workout).subscribe({
      next: () => {
        this.toaster.success('Workout created successfully');
        this.hasWorkout = true;
        this.router.navigate(['/members-under-trainer']);
      },
      error: () => this.toaster.error('Failed to create workout')
    });
  }

  updateWorkout(): void {
    if (!this.validateWorkout()) return;

    this.workoutService.updateWorkout(this.workout.userId, this.workout).subscribe({
      next: () => {
        this.toaster.success('Workout updated successfully');
        this.isEditing = false;
        this.router.navigate(['/members-under-trainer']);
      },
      error: () => this.toaster.error('Failed to update workout')
    });
  }

  deleteWorkout(): void {
    if (confirm('Are you sure you want to delete this workout?')) {
      this.workoutService.deleteWorkout(this.workout.userId).subscribe({
        next: () => {
          this.toaster.success('Workout deleted successfully');
          this.hasWorkout = false;
          this.workout = {
            id: 0,
            userId: this.workout.userId,
            primaryGoal: '',
            targetWeight: 0,
            startDate: '',
            endDate: '',
            workoutFrequency: '',
            durationPerSession: '',
            exerciseRoutine: {},
            mealPlan: {}
          };
          this.workoutDays = [];
          this.router.navigate(['/members-under-trainer']);
        },
        error: () => this.toaster.error('Failed to delete workout')
      });
    }
  }

  cancel(): void {
    this.router.navigate(['/members-under-trainer']);
  }

  editWorkout(): void {
    this.isEditing = true;
    this.generateWorkoutDays();
  }

  private validateWorkout(): boolean {
    const match = this.workout.workoutFrequency.match(/^(\d+)/);
    const frequency = match ? parseInt(match[1], 10) : 0;

    if (isNaN(frequency) || frequency < 1 || frequency > 6) {
      this.toaster.error('Workout frequency must be between 1 and 6 days/week');
      return false;
    }

    const start = new Date(this.workout.startDate);
    const end = new Date(this.workout.endDate);
    const tomorrow = new Date();
    tomorrow.setHours(0, 0, 0, 0);

    if (!this.workout.startDate || !this.workout.endDate || start < tomorrow || end <= start) {
      this.toaster.error('Start date must be from tomorrow and end date must be after start date');
      return false;
    }

    for (const day of this.workoutDays) {
      if (!this.workout.exerciseRoutine[day] || this.workout.exerciseRoutine[day].trim() === '') {
        this.toaster.error(`Exercise routine for ${day} is required`);
        return false;
      }
      if (!this.workout.mealPlan[day] || this.workout.mealPlan[day].trim() === '') {
        this.toaster.error(`Meal plan for ${day} is required`);
        return false;
      }
    }

    return true;
  }
}

