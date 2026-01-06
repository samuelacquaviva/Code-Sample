import { Injectable } from '@angular/core';
import { User } from '../interfaces/user.interface';
import { Need } from '../interfaces/need.interface';

@Injectable({
  providedIn: 'root',
})
export class UserService {
  readonly baseURL = 'http://localhost:8080/user';

  readonly ADMIN_USERNAME = 'admin';

  private user: User | null = null;

  private admin: boolean = false;

  setUser(user: User) {
    this.user = user;
    this.admin = false;
  }

  setAdmin() {
    this.admin = true;
    this.user = null;
  }

  logout() {
    this.admin = false;
    this.user = null;
  }

  isLoggedIn(): boolean {
    return this.isAdmin() || this.isHelper();
  }

  isAdmin(): boolean {
    return this.admin;
  }

  isHelper(): boolean {
    return this.user !== null;
  }

  getUsername(): string {
    if (this.user !== null) {
      return this.user.username;
    } else if (this.isAdmin()) {
      return this.ADMIN_USERNAME;
    } else {
      return '';
    }
  }

  getLoggedInUser(): User | null {
    return this.user;
  }

  isInCart(needName: string): boolean {
    if (this.user !== null) {
      return needName in this.user.fundingBasket;
    } else {
      return false;
    }
  }

  getAmountFunded(needName: string): number {
    if (this.isInCart(needName) && this.user !== null) {
      return this.user.fundingBasket[needName];
    } else {
      return 0;
    }
  }

  async getUser(username: string): Promise<User | null> {
    const response = await fetch(this.baseURL + '/' + username);

    if (response.status === 404) return null;
    return (await response.json()) ?? null;
  }

  async createUser(username: string): Promise<User | null> {
    const response = await fetch(this.baseURL, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ username: username, fundingBasket: {} }),
    });
    if (response.status == 409) return null;
    return (await response.json()) ?? null;
  }

  async addToCart(needName: string, amount: number) {
    const response = await fetch(
      this.baseURL +
        '/' +
        this.user?.username +
        '?needName=' +
        needName +
        '&amount=' +
        amount,
      { method: 'PUT' }
    );
    const responseUser: User = (await response.json()) ?? null;
    if (responseUser !== null) {
      this.user = responseUser;
    }
  }

  async removeFromCart(needName: string) {
    const response = await fetch(
      this.baseURL + '/' + this.user?.username + '/' + needName,
      { method: 'DELETE' }
    );
    const responseUser: User = (await response.json()) ?? null;
    if (responseUser !== null) {
      this.user = responseUser;
    }
  }

  async checkout(needs: Need[]) {
    for (const need of needs) {
      const amountAdded = this.getAmountFunded(need.name);
      need.accumulated += amountAdded;
      const fundResponse = await fetch('http://localhost:8080/needs', {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(need),
      });

      const response = await fetch(
        `${this.baseURL}/${this.user?.username}/${need.name}`,
        { method: 'DELETE' }
      );
      const responseUser: User = (await response.json()) ?? null;
      if (responseUser !== null) {
        this.user = responseUser;
      }
    }
  }
}
