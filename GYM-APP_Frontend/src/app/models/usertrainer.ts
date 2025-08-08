// src/app/models/user.ts



export interface UserTrainer {
 
  userId: number;
  username: string;
  email: string;
  password: string;
  phoneNumber: string;
  gender: string;
  age: number;
  role: string; // Single role as string
  hasWorkout?: boolean; 
}
