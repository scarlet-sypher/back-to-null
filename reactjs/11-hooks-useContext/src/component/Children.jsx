import React, { useContext } from "react";
import { Glb } from "../App";

const Children = () => {
  const { user, setUser } = useContext(Glb);

  return <div>{user} ;</div>;
};

export default Children;
