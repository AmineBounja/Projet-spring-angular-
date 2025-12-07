import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ProductService, Product, Category } from '../../services/product';
import { AuthService } from '../../services/auth';

@Component({
  selector: 'app-products',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './products.html',
  styleUrls: ['./products.scss']
})
export class ProductsComponent implements OnInit {
  products: Product[] = [];
  categories: Category[] = [];
  selectedCategoryId: number | null = null;
  searchTerm = '';
  currentPage = 0;
  totalPages = 0;
  totalElements = 0;
  loading = false;
  currentUser: any = null;
  constructor(
    private productService: ProductService,
    private authService: AuthService
  ) {}

  ngOnInit(): void {
    this.currentUser = this.authService.getCurrentUser();
    this.loadCategories();
    this.loadProducts();
  }

  loadCategories(): void {
    this.productService.getCategories().subscribe({
      next: (categories) => this.categories = categories,
      error: (error) => console.error('Error loading categories:', error)
    });
  }

  loadProducts(): void {

  this.productService.getProducts(
    this.currentPage, 
    12, 
    this.selectedCategoryId || undefined,
    this.searchTerm || undefined
  ).subscribe({
    next: (data) => {
      this.products = data.content;
      this.totalPages = data.totalPages;
      this.totalElements = data.totalElements;
      this.currentPage = data.number;
      this.loading = false;
    },
    error: (error) => {
      console.error('Error loading products:', error);
      this.loading = false;
      this.products = []; // Afficher vide en cas d'erreur
    }
  });
}

  selectCategory(categoryId: number | null): void {
    this.selectedCategoryId = categoryId;
    this.currentPage = 0;
    this.loadProducts();
  }

  onSearch(): void {
    this.currentPage = 0;
    this.loadProducts();
  }

  changePage(page: number): void {
    this.currentPage = page;
    this.loadProducts();
  }

  getTitle(): string {
    if (this.searchTerm) return `Résultats pour "${this.searchTerm}"`;
    if (this.selectedCategoryId) {
      const category = this.categories.find(c => c.id === this.selectedCategoryId);
      return category ? category.name : 'Produits';
    }
    return 'Tous les produits';
  }

  logout(): void {
    this.authService.logout();
  }
}