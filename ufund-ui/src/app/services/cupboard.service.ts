import { Injectable } from '@angular/core';
import { Need, NeedType } from '../interfaces/need.interface';
import { HttpStatusCode } from '@angular/common/http';

@Injectable({
  providedIn: 'root',
})
export class CupboardService {
  readonly url = 'http://localhost:8080/needs';

  async getCupboard(): Promise<Need[]> {
    const response = await fetch(this.url);
    return (await response.json()) ?? [];
  }

  async searchNeeds(name: String): Promise<Need[]> {
    const response = await fetch(this.url + "?name=" + name);
    return (await response.json()) ?? [];
  }

  async createNeed(
    name: string,
    type: string,
    accumulated: number,
    goal: number
  ): Promise<HttpStatusCode> {
    const newNeed: Need = {
      name: name,
      type: type.toUpperCase() as NeedType,
      accumulated: accumulated,
      goal: goal,
    };

    const response = await fetch(this.url, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(newNeed),
    });

    return response.status;
  }

  async updateNeed(
    name: string,
    type: string,
    accumulated: number,
    goal: number
  ): Promise<number> {
    const updatedNeed: Need = {
      name: name,
      type: type.toUpperCase() as NeedType,
      accumulated: accumulated,
      goal: goal,
    };

    const response = await fetch(this.url, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(updatedNeed),
    });
    return response.status;
  }

  async deleteNeed(name: string): Promise<number> {
    const response = await fetch(this.url + '/' + name, {
      method: 'DELETE',
    });
    return response.status;
  }

  async validateBasket(needNames: String[]): Promise<Need[]> {
    const response = await fetch(this.url + '/validate', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(needNames),
    });
    return (await response.json()) ?? [];
  }
}