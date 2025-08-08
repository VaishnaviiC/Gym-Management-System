
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup } from '@angular/forms';
import { PackageService } from '../services/package.service';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';


@Component({
  selector: 'app-package-management',
  standalone: true,
  imports: [CommonModule, FormsModule, ReactiveFormsModule],
  templateUrl: './package-management.component.html',
  styleUrls: ['./package-management.component.css']

})

export class PackageManagementComponent implements OnInit {
  packages: any[] = [];
  packageForm: FormGroup;
  isEditing = false;
  editPackageId!: number;
  showForm = false;

  constructor(private packageService: PackageService, private fb: FormBuilder) {

    this.packageForm = this.fb.group({
      name: [''],
      price: [0],
      durationInDays: [0]
    });
  }

  ngOnInit(): void {
    this.loadPackages();
  }

  loadPackages() {
    this.packageService.getAllPackages().subscribe({
      next: (data) => this.packages = data,

      error: (err) => console.error(err)
    });
  }

  openAddForm() {
    this.isEditing = false;
    this.showForm = true;
    this.packageForm.reset();
  }

  savePackage() {
    const packageData = this.packageForm.value;
    if (this.isEditing) {
      this.packageService.updatePackage(this.editPackageId, packageData).subscribe(() => {
        this.loadPackages();
        this.resetForm();
        import('sweetalert2').then(Swal => {
          Swal.default.fire({
            icon: 'success',
            title: 'Package Updated',
            text: 'The package was updated successfully!',
            timer: 1500,
            showConfirmButton: false
          });
        });
      });
    } else {
      this.packageService.createPackage(packageData).subscribe(() => {
        this.loadPackages();
        this.resetForm();
        import('sweetalert2').then(Swal => {
          Swal.default.fire({
            icon: 'success',
            title: 'Package Added',
            text: 'The package was added successfully!',
            timer: 1500,
            showConfirmButton: false
          });
        });
      });
    }
  }

  editPackage(pkg: any) {
    this.isEditing = true;
    this.editPackageId = pkg.packageId;
    this.packageForm.patchValue(pkg);
    this.showForm = true;

  }

  deletePackage(id: number) {
    import('sweetalert2').then(Swal => {
      Swal.default.fire({
        title: 'Are you sure?',
        text: 'Do you really want to delete this package?',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#d33',
        cancelButtonColor: '#3085d6',
        confirmButtonText: 'Yes, delete it!',
        cancelButtonText: 'Cancel',
        reverseButtons: true
      }).then((result: any) => {
        if (result.isConfirmed) {
          this.packageService.deletePackage(id).subscribe({
            next: () => {
              this.loadPackages();
              Swal.default.fire({
                icon: 'success',
                title: 'Package Deleted',
                text: 'The package was deleted successfully!',
                timer: 1500,
                showConfirmButton: false
              });
            },
            error: (err) => {
              console.error('Delete failed:', err);
              Swal.default.fire({
                icon: 'error',
                title: 'Delete Failed',
                text: 'Failed to delete package. Please check the console for details.'
              });
            }
          });
        }
      });
    });
  }


  cancelForm() {
    this.resetForm();
  }

  resetForm() {
    this.packageForm.reset();
    this.isEditing = false;
    this.showForm = false;
  }
}
