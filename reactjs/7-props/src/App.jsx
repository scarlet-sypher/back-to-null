import React from "react";
import TestChild from "./TestChild";
import DestructureChild from "./DestructureChild";
import PropsObject from "./PropsObjects";
import GeneralProp from "./GeneralProp";
import ArrayProp from "./ArrayProp";
import Button from "./Button";

const obj = {
  name: "Someone",
  age: 34,
};

const list = [1, 2, 3, 4, 5, 6, 7, 8];

const App = () => (
  <div>
    <TestChild name={"Someone"} />
    <DestructureChild name={"someone"} age={24} gen={"male"} x={true} />
    <DestructureChild name={"noone"} age={34} gen={"female"} x={false} />
    <PropsObject info={{ name: "soeone", age: 34 }} />
    <PropsObject info={obj} />

    <GeneralProp name={"someone"} age={34} />

    <ArrayProp props={list} />
    <Button />
  </div>
);

export default App;
