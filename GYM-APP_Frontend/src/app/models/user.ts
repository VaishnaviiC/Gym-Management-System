
export interface User {

 username: string;
 email: string;
 password: string;
 confirmPassword: string;
 gender: 'Male' | 'Female' | 'Other' | string;
 age: number;
 phoneNumber: string;
 role: 'MEMBER' | 'TRAINER' | string;
}
