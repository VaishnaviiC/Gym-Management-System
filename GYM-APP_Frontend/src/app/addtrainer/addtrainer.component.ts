import { Component, OnInit } from '@angular/core';
import { TrainerService } from '../services/trainer.service';
import { ToastrService } from 'ngx-toastr';
import { Trainer } from '../models/trainer';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';


@Component({
  selector: 'app-addtrainer',
  standalone: true,
  imports: [CommonModule,FormsModule],
  templateUrl: './addtrainer.component.html',
  styleUrl: './addtrainer.component.css'
})
export class AddtrainerComponent implements OnInit {

  constructor(private trainerService: TrainerService,private toaster: ToastrService) { }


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


  currentPage = 1;
  itemsPerPage = 5;
  paginatedTrainers: Trainer[] = [];

  get totalPages() {
    return Math.ceil(this.trainers.length / this.itemsPerPage);
  }

  setPaginatedTrainers() {
    const start = (this.currentPage - 1) * this.itemsPerPage;
    this.paginatedTrainers = this.trainers.slice(start, start + this.itemsPerPage);
  }

  nextPage() {
    if (this.currentPage < this.totalPages) {
      this.currentPage++;
      this.setPaginatedTrainers();
    }
  }

  prevPage() {
    if (this.currentPage > 1) {
      this.currentPage--;
      this.setPaginatedTrainers();
    }
  }


  
  selectedTrainer!: Trainer;
 showModal = false

  ngOnInit(): void {
    // Initialization logic if needed
    this.getTrainers();
  }

  
openModal(trainer: Trainer) {
  this.selectedTrainer = {
    ...trainer,
    experience: trainer.experience || 0,
    specialization: trainer.specialization || ''
  };
  this.showModal = true;
}

  confirmClose(event: any) {
    import('sweetalert2').then(Swal => {
      Swal.default.fire({
        title: 'Are you sure?',
        text: 'Are you sure you want to close without saving?',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonText: 'Yes, close it',
        cancelButtonText: 'Cancel',
        reverseButtons: true
      }).then((result: any) => {
        if (result.isConfirmed) {
          this.showModal = false;
        }
      });
    });
  }




  addTrainer() {
    // Validation: experience must be a number, specialization must be only letters
    const experienceValid = typeof this.trainer.experience === 'number' && !isNaN(this.trainer.experience);
    const specializationValid = /^[A-Za-z\s]+$/.test(this.trainer.specialization);

    if (!experienceValid) {
      this.toaster.error('Experience must be a valid number');
      return;
    }
    if (!specializationValid) {
      this.toaster.error('Specialization must contain only letters');
      return;
    }

    this.trainerService.getuserId(this.selectedTrainer.userId).subscribe({
      next: (response) => {
        const userId = response.userId; // Assuming the response contains the user ID
        console.log('User ID:', userId);

        this.trainerService.addTrainerByUserId(userId, this.trainer).subscribe({
          next: (data) => {
            console.log(data);
            // Refresh the list of trainers after adding a new one
            
            import('sweetalert2').then(Swal => {
              Swal.default.fire({
                icon: 'success',
                title: 'Added!',
                text: 'Trainer added successfully',
                showConfirmButton: false,
                timer: 1500
              });
            });
            this.getTrainers();
            this.showModal = false; // Close the modal after adding
          },
          error: (err) => {
            console.error(err);
            import('sweetalert2').then(Swal => {
              Swal.default.fire({
                icon: 'error',
                title: 'Failed!',
                text: 'Trainer Already exists',
                showConfirmButton: true
              });
            });
            this.toaster.error('Failed to add trainer');
          },
        });
      }
    });
  }




  getTrainers() {
    this.trainerService.getTrainers().subscribe({
      next: (data) => {
        this.trainers = data;
        this.setPaginatedTrainers();
        console.log(this.trainers);
        // this.toaster.success('Trainers fetched successfully');
      },
      error: (err) => {
        console.error(err);
        // this.toaster.error('Failed to fetch trainers');
      }
    });
  }
}
