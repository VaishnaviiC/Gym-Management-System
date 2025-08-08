import { Component, OnInit } from '@angular/core';
import { ToastrService } from 'ngx-toastr';
import { TrainerService } from '../services/trainer.service';
import { Trainer } from '../models/trainer';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-member-trainers',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './member-trainers.component.html',
  styleUrl: './member-trainers.component.css'
})
export class MemberTrainersComponent implements OnInit {

selectedTrainerId: number | null = null;



  ngOnInit(): void {
    this.getAllTrainers();  
  }

  constructor(private trainerService: TrainerService, private toaster: ToastrService,private route: Router) {
  }

  trainers: Trainer[] = []; 
  trainer: Trainer = {
    id: 0,
    userId: 0,
    username: '',
    name: '',
    email: '',  
    phoneNumber: '',
    specialization: '',
    experience: 0,
    age: 18,
    gender: ''
  };

  getAllTrainers():void {
    this.trainerService.getAllTrainers().subscribe({
      next: (data) => {
        this.trainers = data;
        console.log('Trainers:', this.trainers);
        this.toaster.success('Trainers fetched successfully');
      },
      error: (error) => {
        this.toaster.error('Error fetching trainers');
      }
    });
  }

selectTrainer(trainer: Trainer): void {
  const memberIdStr = localStorage.getItem('userId'); 
  const trainerId = trainer.userId;  
  const memberId = memberIdStr ? Number(memberIdStr) : null;

  const userRole = localStorage.getItem('role');
  if (userRole === 'ADMIN' || userRole === 'TRAINER') {
    this.toaster.error('Admins and trainers are not allowed to select a trainer');
    return;
  }

  if (!trainerId || !memberId) {
    this.toaster.error('Trainer ID and Member ID are required');
    return;
  }

  if (this.selectedTrainerId) {
    Swal.fire({
      icon: 'error',
      title: 'Sorry',
      text: 'You have already selected a trainer successfully.'
    });
    return;
  }

  this.trainerService.selectTrainer(trainerId, memberId).subscribe({
    next: (data) => {
      console.log('Trainer selected:', data);
      this.selectedTrainerId = trainerId;
      localStorage.setItem('selectedTrainerId', trainerId.toString());
      Swal.fire({
        icon: 'success',
        title: 'Trainer selected successfully'
      });
    },
   error: (err) => {
  Swal.fire({
    icon: 'error',
   
    text: 'Sorry, you have already selected a trainer.'
  });
}

  });
}
  

  

}
