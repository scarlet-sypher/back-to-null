import React from "react";

const DestructureChild = ({ name, age, gen, x }) => (
  <div className={x ? "border-2 border-red-500" : "border-5 border-green-500"}>
    <p>{name}</p>
    <p>{age}</p>
    <p>{gen}</p>
  </div>
);

export default DestructureChild;
