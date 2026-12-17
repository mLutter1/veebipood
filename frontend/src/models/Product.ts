import type { SubCategory } from "./SubCategory";

export type Product = {
    id?: number;
    name: string;
    price: number;
    active: boolean;
    image: string;
    description: string;
    stock: number;
    subCategory: SubCategory;
}