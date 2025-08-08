import { Routes } from '@angular/router';
import { SingupComponent } from './singup/singup.component';
import { LoginComponent } from './login/login.component';
import { TrainerComponent } from './trainer/trainer.component';
import { NavbarComponent } from './navbar/navbar.component';
import { BmiCalculatorComponent } from './bmi-calculator/bmi-calculator.component';
import { PackageManagementComponent } from './package-management/package-management.component';
import { MemberPackageComponent } from './member-package/member-package.component';
import { AddtrainerComponent } from './addtrainer/addtrainer.component';

import { MemberTrainersComponent } from './member-trainers/member-trainers.component';
import { WorkoutComponent } from './workout/workout.component';
import { MembersUnderTrainerComponent } from './members-under-trainer/members-under-trainer.component';
import { AdmindashboardComponent } from './admindashboard/admindashboard.component';
import { MemberWorkoutViewComponent } from './member-workout-view/member-workout-view.component';
import { MemberMembershipViewComponent } from './member-membership-view/member-membership-view.component';
import  {MemberTrainerViewComponent} from './member-trainer-view/member-trainer-view.component';
import { EditprofileComponent } from './editprofile/editprofile.component';
import { PaymentComponent } from './payment/payment.component';




export const routes: Routes = [
     { path: '', redirectTo: '/member-packages', pathMatch: 'full' },
  { path: 'register', component: SingupComponent },
  
  { path: 'login', component: LoginComponent },
  { path: 'navbar', component: NavbarComponent },
  { path: 'trainer', component: TrainerComponent },
  { path: 'bmi-calculator', component: BmiCalculatorComponent },
  { path: 'packages', component: PackageManagementComponent },
  { path: 'member-packages', component: MemberPackageComponent },
  { path: 'add-trainer', component: AddtrainerComponent },
  { path: 'admin-dashboard', component: AdmindashboardComponent },
  { path: 'member-trainers', component: MemberTrainersComponent },
  { path: 'workout/:userId', component: WorkoutComponent },
  { path: 'members-under-trainer', component: MembersUnderTrainerComponent },

   {
    path: 'workout-view',
    component:MemberWorkoutViewComponent
  },
  
  { 
    path: 'membership-view', 
    component: MemberMembershipViewComponent 
  },

  { 
    path: 'trainerview', 
    component: MemberTrainerViewComponent
  },
 
  
{ 
    path: 'editprofile', 
    component: EditprofileComponent
  },

  { 
    path: 'payment', 
    component: PaymentComponent
  },

  
  

  

];
