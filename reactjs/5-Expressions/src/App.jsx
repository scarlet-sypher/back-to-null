import React from "react";

const ins = "text-3xl font-mono";

const App = () => (
  <div>
    <p>{2 + 2}</p>

    <h1>They call me {name} </h1>

    <p className={ins}>
      This is working and is a cool shit that we can use!!..
    </p>
  </div>
);

const name = "Someone";

export default App;
