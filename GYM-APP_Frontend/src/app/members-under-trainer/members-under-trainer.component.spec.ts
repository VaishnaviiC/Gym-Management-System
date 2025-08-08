import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MembersUnderTrainerComponent } from './members-under-trainer.component';

describe('MembersUnderTrainerComponent', () => {
  let component: MembersUnderTrainerComponent;
  let fixture: ComponentFixture<MembersUnderTrainerComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MembersUnderTrainerComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MembersUnderTrainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
