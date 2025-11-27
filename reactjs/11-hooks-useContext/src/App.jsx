import React, { createContext, useState } from "react";
import Child from "./component/Child";

export const Glb = createContext();

const App = () => {
  const [user, setUser] = useState("Someone");

  return (
    <Glb.Provider value={{ user, setUser }}>
      <div>
        <h1>This is working</h1>
        <Child />
      </div>
    </Glb.Provider>
  );
};

export default App;
