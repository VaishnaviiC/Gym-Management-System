import { Component, OnInit } from '@angular/core';

import { TrainerService } from '../services/trainer.service';
import { ToastrService } from 'ngx-toastr';
import { UserTrainer } from '../models/usertrainer';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';


@Component({
  selector: 'app-admindashboard',
  standalone: true,
  imports: [CommonModule,FormsModule,RouterModule],
  templateUrl: './admindashboard.component.html',
  styleUrl: './admindashboard.component.css'
})
export class AdmindashboardComponent implements OnInit {
users: UserTrainer[] = [];
totalPages: number = 0;
currentPage: number = 0;
pageSize: number = 5;
  ngOnInit(): void {
    this.showUsers = true; // Initialize showUsers to true to display users on load
    this.getUsers(); 
  }



  constructor(private trainerService: TrainerService,private toaster: ToastrService) {
    
  }

  // Add any methods or properties needed for the admin dashboard functionality


  user:UserTrainer = {
    userId: 0,
    username: '',
    email: '',
    password: '',
    phoneNumber: '',
    role: '', // <-- single role as string
    gender: '',
    age: 0
  };
  
  showUsers: boolean = false;

  
toggleUsers(): void {
 this.showUsers = !this.showUsers;
 
if (this.showUsers) {
 this.getUsers();
 }
 }

 selectedUser: UserTrainer | null = null;

openDeleteModal(user: UserTrainer) {
  this.selectedUser = user;
  const modal = new (window as any).bootstrap.Modal(document.getElementById('deleteModal'));
  modal.show();
}

closeDeleteModal() {
  const modal = (window as any).bootstrap.Modal.getInstance(document.getElementById('deleteModal'));
  modal.hide();
  this.selectedUser = null;
}

confirmDelete() {
  if (this.selectedUser) {
    this.deleteUser(this.selectedUser.userId);
    this.closeDeleteModal();
  }
}


getPageArray(): number[] {
  return Array(this.totalPages).fill(0).map((_, i) => i);
}



  getUsers(page: number = 0, size: number = 5 ) {
    this.trainerService.getAllUsers(page, size,["MEMBER","TRAINER"]).subscribe(
      {
        next: (response: any) => {
          console.log('Fetched users:', response);
            this.users = response.content;
            this.totalPages = response.page.totalPages;
            this.currentPage = page;  
            this.pageSize = response.pageSize;
          
          console.log("total pages:", this.totalPages);
          console.log("current page:", this.currentPage);
        
        },
        error: (error) => {
          console.error('Error fetching users:', error);
          
        }
      }
  );
}

  deleteUser(userId: number) {
    console.log('Deleting user with ID:', userId);
    this.trainerService.deleteUser(userId).subscribe({
      next: (response) => {
        console.log('User deleted successfully:', response);
        // Show SweetAlert2 success message
        import('sweetalert2').then(Swal => {
          Swal.default.fire({
            icon: 'success',
            title: 'Deleted!',
            text: 'User deleted successfully',
            showConfirmButton: false,
            timer: 1500
          });
        });
        this.getUsers(); // Refresh the user list after deletion
      },
      error: (error) => {
        console.error('Error deleting user:', error);
        this.toaster.error('Failed to delete user');
      }
    });
  }

}
