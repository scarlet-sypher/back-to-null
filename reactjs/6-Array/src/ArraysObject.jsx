import React from "react";

const arr = [
  { id: 1, name: "someone", age: 24 },
  { id: 2, name: "anyone", age: 23 },
  { id: 3, name: "somebody", age: 45 },
];

const ArraysObject = () => (
  <div>
    <h1>Users</h1>
    <ul>
      {arr.map((value) => (
        <li key={value.id}>
          {value.name} is {value.age} yrs old
        </li>
      ))}
    </ul>
  </div>
);

export default ArraysObject;
