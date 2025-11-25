import React from "react";

const user = [
  { name: "someone", age: 23, gen: "male" },
  { name: "noone", age: 34, gen: "female" },
  { name: "deg", age: 53, gen: "male" },
];

const Destructure = () => (
  <div>
    {user.map(({ name, gen, age }, index) => (
      <ul key={index}>
        <li>{name}</li>
        <li>{gen}</li>
        <li>{age}</li>
      </ul>
    ))}
  </div>
);

export default Destructure;
