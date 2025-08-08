export interface Workout {
    id:number,
    userId:number,
    primaryGoal:string,
    targetWeight:number,
    startDate: string,
    endDate: string,
    workoutFrequency: string,
    durationPerSession: string,
    exerciseRoutine: { [day: string]: string };
    mealPlan: { [day: string]: string };
}
