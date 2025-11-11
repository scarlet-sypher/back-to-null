import React from "react";

const product = {
  name: "mouse",
  doe: new Date(),
  mrp: 43,
};

const ProductInfo = () => (
  <div>
    <ul>
      <li>{product.name}</li>
      <li>{product.doe.toLocaleDateString()}</li>
      <li>{product.mrp}</li>
    </ul>
  </div>
);
export default ProductInfo;
