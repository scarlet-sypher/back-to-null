import React, { useReducer } from "react";

const initialState = { count: 0 };

const reducer = (state, action) => {
  switch (action.type) {
    case "increment":
      return { ...state, count: state.count + 1 };

    case "deremenet":
      return { ...state, count: state.count - 1 };

    case "reset":
      return { ...state, count: 0 };

    default:
      return state;
  }
};

const App = () => {
  const [state, dispatch] = useReducer(reducer, initialState);

  return (
    <div>
      <h1 className="text-center text-4xl font-mono">count : {state.count}</h1>

      <button
        onClick={() => dispatch({ type: "increment" })}
        className="mx-2 border-2 px-4 py-1 rounded-xl text-center font-bold font-mono"
      >
        +
      </button>
      <button
        onClick={() => dispatch({ type: "deremenet" })}
        className="mx-2 border-2 px-4 py-1 rounded-xl text-center font-bold font-mono"
      >
        -
      </button>
      <button
        onClick={() => dispatch({ type: "reset" })}
        className="mx-2 border-2 px-4 py-1 rounded-xl text-center font-bold font-mono"
      >
        0
      </button>
    </div>
  );
};

export default App;
