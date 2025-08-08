import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MemberMembershipViewComponent } from './member-membership-view.component';

describe('MemberMembershipViewComponent', () => {
  let component: MemberMembershipViewComponent;
  let fixture: ComponentFixture<MemberMembershipViewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MemberMembershipViewComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MemberMembershipViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
