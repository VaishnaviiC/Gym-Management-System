import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterModule } from '@angular/router';
import { PackageService } from '../services/package.service';
import { AuthService } from '../services/auth.service';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';
import { MembershipService } from '../services/membership.service';

@Component({
  selector: 'app-member-package',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './member-package.component.html',
  styleUrls: ['./member-package.component.css']
})
export class MemberPackageComponent implements OnInit {

  packages: any[] = [];
  memberships: any[] = [];
  userId: number = 0;

  constructor(
    private packageService: PackageService,
    private membershipService: MembershipService,
    private router: Router,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.userId = Number(localStorage.getItem('userId')); 
    this.loadPackages();

    this.membershipService.getMembershipsByUserId(this.userId).subscribe(data => {
      this.memberships = data;
    });
  }

  loadPackages(): void {
    this.packageService.getAllPackages().subscribe({
      next: (data) => this.packages = data,
      error: (err) => console.error('Failed to load packages:', err)
    });
  }

  enrollAndPay(packageId: number, amount: number): void {
    const hasActive = this.memberships.some(m => new Date(m.endDate) > new Date());

    if (hasActive) {
      Swal.fire({
        icon: 'warning',
        title: 'Active Plan',
        text: 'You already have an active package. You can buy a new one after it expires.',
        confirmButtonText: 'OK'
      });
      return;
    }

    if (this.authService.isAuthenticated()) {
      this.router.navigate(['/payment'], {
        queryParams: { packageId, amount }
      });
    } else {
      this.router.navigate(['/login'], {
        queryParams: {
          redirectTo: '/payment',
          packageId,
          amount
        }
      });
    }
  }
}
