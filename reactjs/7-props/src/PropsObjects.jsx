import React from "react";

const PropsObject = ({ info }) => {
  return (
    <div>
      <h1>
        {info.name} + {info.age}
      </h1>
    </div>
  );
};

export default PropsObject;
