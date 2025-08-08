import Swal from 'sweetalert2';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule, Location } from '@angular/common';
 
@Component({
  selector: 'app-bmi-calculator',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './bmi-calculator.component.html',
  styleUrls: ['./bmi-calculator.component.css']
})
export class BmiCalculatorComponent {
  height: number = 0;
  weight: number = 0;
  bmiResult: number | null = null;
  bmiCategory: string = '';
  courseSuggestion: string = '';
 
  constructor(private location: Location) {}
 
  calculateBMI() {
    if (!this.height || !this.weight || this.height <= 0 || this.weight <= 0) {
      this.bmiResult = null;
      this.bmiCategory = '';
      this.courseSuggestion = '';
      Swal.fire({
        icon: 'warning',
        title: 'Input Required',
        text: 'Please enter both height and weight greater than 0.'
      });
      return;
    }
    const heightInMeters = this.height / 100;
    this.bmiResult = +(this.weight / (heightInMeters * heightInMeters)).toFixed(2);

    if (this.bmiResult < 18.5) {
      this.bmiCategory = 'Underweight';
      this.courseSuggestion = 'Strength & Nutrition Program';
    } else if (this.bmiResult < 24.9) {
      this.bmiCategory = 'Normal';
      this.courseSuggestion = 'General Fitness & Endurance';
    } else if (this.bmiResult < 29.9) {
      this.bmiCategory = 'Overweight';
      this.courseSuggestion = 'Weight Loss & Cardio Program';
    } else {
      this.bmiCategory = 'Obese';
      this.courseSuggestion = 'Intensive Weight Loss & Diet Counseling';
    }
  }
 
  goBack() {
    this.location.back();
  }
}