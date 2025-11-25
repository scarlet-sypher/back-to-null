import React from "react";

const GeneralProp = (prop) => {
  return (
    <div>
      <h1>{prop.name}</h1>
      <h1>{prop.age}</h1>
    </div>
  );
};

const GenetalPropII = ({ name, age }) => (
  <div>
    <h1>{name}</h1>
    <h1>{age}</h1>
  </div>
);

export default GeneralProp;
