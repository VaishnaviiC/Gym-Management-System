import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Workout } from '../models/workout';
import { WorkoutService } from '../services/workout.service';

@Component({
  selector: 'app-member-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './member-workout-view.component.html',
  styleUrl: './member-workout-view.component.css'
  
})
export class MemberWorkoutViewComponent implements OnInit {
  workout!: Workout;

  constructor(private workoutService: WorkoutService) {}

  ngOnInit(): void {
    const userId = Number(localStorage.getItem('userId')); 
    this.workoutService.getWorkoutByUserId(userId).subscribe(data => {
      this.workout = data;
    });
  }

  getKeys(obj: any): string[] {
    return Object.keys(obj);
  }
}
