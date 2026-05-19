import React from 'react';
import { productos } from '../data/products';
import ProductCard from './ProductCard';

const ProductGrid = () => {
  return (
    <div className="products-grid">
      {productos.map(producto => (
        <ProductCard key={producto.id} product={producto} />
      ))}
    </div>
  );
};

export default ProductGrid;
