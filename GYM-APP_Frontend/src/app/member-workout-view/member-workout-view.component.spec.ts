import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MemberWorkoutViewComponent } from './member-workout-view.component';

describe('MemberWorkoutViewComponent', () => {
  let component: MemberWorkoutViewComponent;
  let fixture: ComponentFixture<MemberWorkoutViewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MemberWorkoutViewComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MemberWorkoutViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
