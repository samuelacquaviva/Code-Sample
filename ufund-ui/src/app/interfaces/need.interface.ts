export enum NeedType {
  GENERAL = 'GENERAL',
  WATER = 'WATER',
  FOOD = 'FOOD',
  MEDICAL = 'MEDICAL',
  EDUCATION = 'EDUCATION',
}

export interface Need {
  name: string;
  type: NeedType;
  accumulated: number;
  goal: number;
}