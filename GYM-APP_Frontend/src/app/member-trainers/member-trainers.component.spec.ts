import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MemberTrainersComponent } from './member-trainers.component';

describe('MemberTrainersComponent', () => {
  let component: MemberTrainersComponent;
  let fixture: ComponentFixture<MemberTrainersComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MemberTrainersComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MemberTrainersComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
