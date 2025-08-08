import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MemberTrainerViewComponent } from './member-trainer-view.component';

describe('MemberTrainerViewComponent', () => {
  let component: MemberTrainerViewComponent;
  let fixture: ComponentFixture<MemberTrainerViewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MemberTrainerViewComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MemberTrainerViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
