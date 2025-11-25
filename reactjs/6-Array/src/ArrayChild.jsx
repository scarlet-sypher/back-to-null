import React from "react";
import ArrayComponent from "./ArrayComponent";

const user = [
  { name: "Someone", gender: "Male" },
  { name: "Noone", gender: "female" },
];

const ArrayChild = () => (
  <ul>
    {user.map((value, index) => (
      <ArrayComponent key={index} name={value.name} gender={value.gender} />
    ))}
  </ul>
);

export default ArrayChild;
