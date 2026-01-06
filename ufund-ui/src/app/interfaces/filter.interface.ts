import { NeedType } from "./need.interface";

export enum SortBy {
  ALPHABETICAL = 'ALPHABETICAL',
  RAISED = 'RAISED',
  GOAL = 'GOAL',
}

export enum Order {
  ASCENDING = 'ASCENDING',
  DESCENDING = 'DESCENDING',
}

export interface FilterConfig {
  sortBy: SortBy | '';
  type: NeedType | '';
  order: Order | '';
  search: string;
}
