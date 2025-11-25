import React from "react";

const ArrayProp = ({ props }) => {
  return (
    <div>
      <ul>
        {props.map((value, index) => (
          <li key={index}> {value} </li>
        ))}
      </ul>
    </div>
  );
};

export default ArrayProp;
