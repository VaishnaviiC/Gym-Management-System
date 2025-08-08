export interface GymPackage {
    packageId?: number;
    name: string;
    price: number;
    durationInDays: number;
  }
  
  export type MemberShipStatus = 'ACTIVE' | 'EXPIRED';
  
  export interface Membership {
    membershipId: number;
    userId: number;
    gymPackage: GymPackage;
    startDate: string;
    endDate: string;
    status: MemberShipStatus;
  }
  