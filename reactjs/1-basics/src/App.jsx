import Greet from "./components/Greet";
import Header, { Name } from "./components/Header";
import { name, greet, user } from "./components/NamedFunction";

const App = () => {
  return (
    <>
      <Greet />
      <Header />
      {Name}

      {name}
      <button onClick={greet}>Submit</button>
      {user.age}
    </>
  );
};

export default App;
