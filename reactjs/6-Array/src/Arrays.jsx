import React from "react";

const arr = ["a", "b", "c", "d"];

const Arrays = () => (
  <div>
    <ul>
      {arr.map((value, index) => (
        <li key={index}>
          {value} | {index}
        </li>
      ))}
    </ul>
  </div>
);

export default Arrays;
