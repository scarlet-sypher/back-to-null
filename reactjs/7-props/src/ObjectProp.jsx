import React from "react";

//All the methods to handle Object as props

const ObjectProp = (prop) => (
  <div>
    <h1>{prop.obj.name}</h1>
    <h1>{prop.obj.age}</h1>
  </div>
);

const ObjectPropII = ({ prop }) => (
  <div>
    <h1>{prop.name}</h1>
    <h1>{prop.age}</h1>
  </div>
);

const ObjectPropIII = ({ obj: { name, age } }) => {
  <div>
    <h1>{name}</h1>
    <h1>{age}</h1>
  </div>;
};

export default ObjectProp;
