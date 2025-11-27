import React, { createContext, useState } from "react";

export const Glb = createContext();

const Parent = () => {
  const [user, setUser] = useState("Anyone");

  return (
    <Glb.Provider value={{ user, setUser }}>
      <h1>this is user in parent {user}</h1>

      <Children />
    </Glb.Provider>
  );
};

export default Parent;
