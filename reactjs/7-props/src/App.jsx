import React from "react";
import TestChild from "./TestChild";
import DestructureChild from "./DestructureChild";

const App = () => (
  <div>
    <TestChild name={"Someone"} />
    <DestructureChild name={"someone"} age={24} gen={"male"} x={true} />
    <DestructureChild name={"noone"} age={34} gen={"female"} x={false} />
  </div>
);

export default App;
