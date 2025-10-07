import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CourseService } from './services/course.service';
import { Course } from './models/course';
import { Observable } from 'rxjs';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class AppComponent implements OnInit {

  courses$: Observable<Course[]>;
  form: FormGroup;

  constructor(
    private courseService: CourseService,
    private formBuilder: FormBuilder
  ) {
    this.form = this.formBuilder.group({
      titulo: ['', [Validators.required]],
      categoria: ['', [Validators.required]],
      cargaHoraria: [null, [Validators.required, Validators.min(1)]]
    });
    this.courses$ = new Observable<Course[]>();
  }

  ngOnInit(): void {
    this.loadCourses();
  }
  
  loadCourses() {
    this.courses$ = this.courseService.list();
  }

  onSubmit() {
    if (this.form.invalid) {
      alert('Por favor, preencha todos os campos corretamente.');
      return;
    }
    
    this.courseService.create(this.form.value).subscribe({
      next: () => {
        this.loadCourses();
        this.form.reset();
        alert('Curso criado com sucesso!');
      },
      error: (err: any) => {
        console.error('Erro ao criar curso:', err);
        const errorMessage = err.error?.message || err.message || 'Erro desconhecido ao criar curso.';
        alert(`Erro ao criar curso: ${errorMessage}`);
      }
    });
  }
}