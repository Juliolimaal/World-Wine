import { Component, inject, signal } from '@angular/core';
import { DecimalPipe } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { WineCategory } from '../../models/wine';
import { WineService } from '../../services/wine.service';

@Component({ selector: 'app-wine-form', imports: [ReactiveFormsModule, RouterLink, DecimalPipe], templateUrl: './wine-form.html' })
export class WineForm {
  private readonly formBuilder = inject(FormBuilder);
  readonly catalog = inject(WineService);
  readonly message = signal('');
  readonly saving = signal(false);
  readonly form = this.formBuilder.nonNullable.group({
    name: ['', [Validators.required, Validators.minLength(2)]],
    subtitle: ['', Validators.required],
    description: ['', [Validators.required, Validators.minLength(12)]],
    price: [0, [Validators.required, Validators.min(0.01)]],
    category: ['red' as WineCategory, Validators.required],
    image: ['/images/image-wine-red-alesia.png', Validators.required],
    region: ['', Validators.required],
  });

  constructor() {
    this.catalog.loadWines();
  }

  submit(): void {
    this.message.set('');
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.saving.set(true);
    const { name, subtitle, description, price, category, image, region } = this.form.getRawValue();
    this.catalog.createWine({ name, subtitle, description, price, category, image, region }).subscribe({
      next: (wine) => {
        this.catalog.addToCatalog(wine);
        this.message.set('Vinho cadastrado com sucesso na API!');
        this.form.reset({
          name: '',
          subtitle: '',
          description: '',
          price: 0,
          category: 'red',
          image: '/images/image-wine-red-alesia.png',
          region: '',
        });
        this.saving.set(false);
      },
      error: (error: Error) => {
        this.message.set(error.message || 'Não foi possível cadastrar o vinho. Verifique se a API Spring Boot está rodando na porta 8080.');
        this.saving.set(false);
      },
    });
  }

  remove(id: number | string): void {
    this.message.set('');
    this.catalog.deleteWine(id).subscribe({
      next: () => {
        this.catalog.removeFromCatalog(id);
        this.message.set('Vinho removido do catálogo.');
      },
      error: () => this.message.set('Não foi possível remover o vinho. Verifique a conexão com a API Spring Boot.'),
    });
  }
}
