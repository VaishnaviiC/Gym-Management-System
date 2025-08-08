import { Component, OnInit } from '@angular/core';
import { TrainerService } from '../services/trainer.service';
import { ToastrService } from 'ngx-toastr';
import { Trainer } from '../models/trainer';
 
import { ActivatedRoute } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
 
@Component({
  selector: 'app-trainer',
  standalone: true,
  imports: [CommonModule,FormsModule],
  templateUrl: './trainer.component.html',
  styleUrl: './trainer.component.css'
})
export class TrainerComponent implements OnInit {
 
  // trainerId!: number | null ;
  memberId!: number | null ;
 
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




 
  ngOnInit(): void {
    this.getAllTrainers();  
  }
 
  constructor(private trainerService: TrainerService,private toaster: ToastrService,private route:ActivatedRoute) {}
 
 
 confirmAction: 'update' | 'delete' = 'update';
  selectedTrainerForAction: any = null;

  openConfirmModal(action: 'update' | 'delete', trainer: any) {
    this.confirmAction = action;
    this.selectedTrainerForAction = trainer;
    // Show Bootstrap modal
    const modal = new (window as any).bootstrap.Modal(document.getElementById('confirmModal'));
    modal.show();
  }

  closeConfirmModal() {
    const modal = (window as any).bootstrap.Modal.getInstance(document.getElementById('confirmModal'));
    modal.hide();
    this.selectedTrainerForAction = null;
  }

  confirmUpdate() {
    this.saveTrainer(this.selectedTrainerForAction);
    this.closeConfirmModal();
  }

  confirmDelete() {
    this.deleteTrainer(this.selectedTrainerForAction.id);
    this.closeConfirmModal();
  }

 
saveTrainer(trainer: any) {
  this.trainerService.updateTrainer(trainer.id, trainer).subscribe({
    next: (res) => {
      console.log('Success response:', res);
      this.toaster.success('Trainer details saved successfully');
    },
    error: (err) => {
      console.error('Error response:', err);
      this.toaster.error('Failed to save trainer details');
    }
  });
}

 
 
deleteTrainer(id: number) {
    this.trainerService.deleteTrainer(id).subscribe({
      next: (data) => {
        console.log(data);
        this.toaster.success('Trainer deleted successfully');
        this.getAllTrainers(); // Refresh the list after deletion
      },
      error: (err) => {
        console.error(err);
        this.toaster.error('Failed to delete trainer');
      }
    });
  }
 
  getTrainerById(id: number) {
    this.trainerService.getTrainerById(id).subscribe({
      next: (data) => {
        console.log(data);
        this.toaster.success('Trainer retrieved successfully');
      },
      error: (err) => {
        console.error(err);
        this.toaster.error('Failed to retrieve trainer');
      }
    });
  }
 
  getAllTrainers() {
    this.trainerService.getAllTrainers().subscribe({
      next: (data) => {
        console.log(data);
        this.trainers = data;
        this.toaster.success('All trainers retrieved successfully');
      },
      error: (err) => {
        console.error(err);
        this.toaster.error('Failed to retrieve trainers');
      }
    });
  }
 
//  selectTrainer(id:number) {
//   this.route.queryParamMap.subscribe(params => {
//     const trainerId = params.get('id');
//     const memberId = localStorage.getItem('userId');
//     const userRole = localStorage.getItem('role');
 
//     console.log(`Trainer ID: ${trainerId}, Member ID: ${memberId}, Role: ${userRole}`);
 
//     if (userRole === 'ADMIN' || userRole  === 'TRAINER') {
//       this.toaster.error('Admins are not allowed to select a trainer');
//       return;
//     }
 
//     if (!trainerId || !memberId) {
//       this.toaster.error('Trainer ID and Member ID are required');
//       return;
//     }
 
//     this.trainerService.selectTrainer(trainerId, memberId).subscribe({
//       next: (data) => {
//         console.log(data);
//         this.toaster.success('Trainer selected successfully');
//       },
//       error: (err) => {
//         console.error(err);
//         this.toaster.error('Failed to select trainer');
//       }
//     });
//   });
// }
 
 
    getMembersUnderTrainer() {
    const trainerIdStr = localStorage.getItem('userId');
    console.log(`Trainer ID from localStorage: ${trainerIdStr}`);
 
    if (trainerIdStr !== null) {
      const trainerId = Number(trainerIdStr);
      if (!isNaN(trainerId)) {
        this.trainerService.getMembersUnderTrainer(trainerId).subscribe({
          next: (data) => {
            console.log(data);
            this.toaster.success('Members under trainer retrieved successfully');
          },
          error: (err) => {
            console.error(err);
            this.toaster.error('Failed to retrieve members under trainer');
          }
        });
      } else {
        this.toaster.error('Trainer ID is not a valid number');
      }
    } else {
      this.toaster.error('Trainer ID is not available');
    }
  }
}
