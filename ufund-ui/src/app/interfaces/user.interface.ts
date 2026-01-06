import {Need} from './need.interface'

export interface User {
    username: string
    fundingBasket: Record<string, number>
}