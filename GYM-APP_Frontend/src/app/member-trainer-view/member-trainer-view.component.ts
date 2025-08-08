import { Component, OnInit } from '@angular/core';
import { TrainerService } from '../services/trainer.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-member-trainer-view',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './member-trainer-view.component.html',
  styleUrl: './member-trainer-view.component.css'
})
export class MemberTrainerViewComponent implements OnInit {
  trainers: any[] = [];

  constructor(private trainerService: TrainerService) {}

  ngOnInit(): void {
    const memberId = Number(localStorage.getItem('userId'));
    if (memberId) {
      this.trainerService.getTrainerOfMember(memberId).subscribe({
        next: (data) => {
          this.trainers = Array.isArray(data) ? data : (data ? [data] : []);
          console.log('Trainer data:', data); 
        },
        error: (err) => {
          console.error('API error:', err);
          this.trainers = [];
        }
      });
    }
  }
}
