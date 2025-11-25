import React from "react";

const User = () => (
  <div>
    <h1>This is user</h1>
  </div>
);

const Admin = () => (
  <div>
    <h1>This is admin</h1>
  </div>
);

const UserStatus = ({ loggedIn, isAdmin }) => (
  <div>{loggedIn && isAdmin ? <User /> : <Admin />}</div>
);

export default UserStatus;
