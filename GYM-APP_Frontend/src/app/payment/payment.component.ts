import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router } from '@angular/router';
import { PaymentService } from '../services/payment.service';
 
@Component({
  selector: 'app-payment',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './payment.component.html',
  styleUrl: './payment.component.css'
})
export class PaymentComponent implements OnInit {
  paymentDetails: { userId: number | null, packageId: number | null, amount: number | null } = {
    userId: null,
    packageId: null,
    amount: null
  };
  paymentUrl: string | null = null;
  errorMsg: string | null = null;
  loading = false;
 
  constructor(
    private paymentservice: PaymentService,
    private router: Router,
    private route: ActivatedRoute //
  ) {}
 
 ngOnInit(): void {
  this.route.queryParams.subscribe((params: any) => {
    if (params['packageId']) {
      this.paymentDetails.packageId = +params['packageId'];
    }
    if (params['amount']) {
      this.paymentDetails.amount = +params['amount'];
    }
 
    const userId = localStorage.getItem('userId');
    if (userId) {
      this.paymentDetails.userId = +userId;
    }
 
    const paymentInProgress = localStorage.getItem('paymentInProgress');
    if (paymentInProgress) {
      localStorage.removeItem('paymentInProgress');
      this.router.navigate(['/membership-view']);
    }
  });
}
 
  redirectToPayment() {
  if (this.paymentUrl) {
    localStorage.setItem('paymentInProgress', 'true');
    window.open(this.paymentUrl, '_blank'); // Opens in a new tab
  } else {
    this.errorMsg = 'Payment URL is not available.';
  }
}
 
 
 
createPayment() {
    this.loading = true;
    this.errorMsg = null;
    this.paymentUrl = null;
    this.paymentservice.createPayment(this.paymentDetails)
      .subscribe({
        next: (res) => {
          this.loading = false;
          if (res && res.paymentUrl) {
            this.paymentUrl = res.paymentUrl;
           
          } else {
            this.errorMsg = 'Payment link not generated. Please try again.';
          }
        },
        error: (err) => {
          this.loading = false;
          this.errorMsg = err?.error?.message || 'Payment creation failed. Please try again.';
        }
      });
  }
 
}