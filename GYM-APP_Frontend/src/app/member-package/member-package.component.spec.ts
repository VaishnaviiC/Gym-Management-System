import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MemberPackageComponent } from './member-package.component';

describe('MemberPackageComponent', () => {
  let component: MemberPackageComponent;
  let fixture: ComponentFixture<MemberPackageComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MemberPackageComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MemberPackageComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
