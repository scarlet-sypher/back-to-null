import React from "react";

const isActive = [
  { name: "someone", active: true, gender: "male" },
  { name: "noone", active: false, gender: "female" },
  { name: "cool", active: true, gender: "male" },
  { name: "hgehehehehe", active: false, gender: "female" },
];

const ConditionalRender = () => (
  <div>
    <ul>
      {isActive.map((value, index) => (
        <li
          key={index}
          className={
            value.active ? "text-green-600 font-bold" : "text-red-600 font-bold"
          }
        >
          i'm {value.name} and i m a {value.gender}
        </li>
      ))}
    </ul>
  </div>
);

export default ConditionalRender;
