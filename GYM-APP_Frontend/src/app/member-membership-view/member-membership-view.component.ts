import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Membership } from '../models/membership'
import { MembershipService } from '../services/membership.service'

@Component({
  selector: 'app-member-membership-view',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './member-membership-view.component.html',
  styleUrls: ['./member-membership-view.component.css']
})
export class MemberMembershipViewComponent implements OnInit {
  memberships: Membership[] = [];

  constructor(private membershipService: MembershipService) {}

  ngOnInit(): void {
    const userId = Number(localStorage.getItem('userId'));
    if (userId) {
      this.membershipService.getMembershipsByUserId(userId).subscribe(data => {
        this.memberships = data;
      });
    }
  }
}
