import React from "react";
import Weather from "./Weather";
import UserStatus from "./UserStatus";

const App = () => (
  <div>
    <Weather temp={43} />
    <UserStatus loggedIn={true} isAdmin={false} />
  </div>
);

export default App;
