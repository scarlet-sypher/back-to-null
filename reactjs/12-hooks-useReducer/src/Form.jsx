import React, { useReducer } from "react";

const initialState = {
  name: "",
  email: "",
  password: "",
  gender: "",
  acceptedTerms: false,
};

const reducer = (state, action) => {
  switch (action.type) {
    case "Inputs":
      return { ...state, [action.field]: action.value };

    case "reset":
      return initialState;

    default:
      return state;
  }
};

const App = () => {
  const [state, dispatch] = useReducer(reducer, initialState);

  const handleChange = (event) => {
    dispatch({
      type: "Inputs",
      field: event.target.name,
      value:
        event.targeventt.type === "checkbox"
          ? event.target.checked
          : event.target.value,
    });
  };
  return (
    <>
      <form action="" onSubmit={handleSubmit}>
        <input
          type="text"
          name="name"
          value={state.name}
          onChange={handleChange}
          placeholder="name"
        />

        <input
          type="text"
          name="password"
          value={state.name}
          onChange={handleChange}
          placeholder="email"
        />

        <input
          type="text"
          name="email"
          value={state.name}
          onChange={handleChange}
          placeholder="pasword"
        />

        <label>
          <input
            type="radio"
            name="gender"
            value="male"
            checked={state.gender === "male"}
            onChange={handleChange}
          />
          Male
        </label>

        <label>
          <input
            type="radio"
            name="gender"
            value="female"
            checked={state.gender === "female"}
            onChange={handleChange}
          />
          female
        </label>

        <label>
          <input
            type="checkbox"
            name="acceptedTerms"
            checked={state.acceptedTerms}
            onChange={handleChange}
          />
          Accept this is sidasdlfks
        </label>

        <button type="submit">submit</button>

        <button type="button" onClick={() => dispatch({ type: "reset" })}>
          reset
        </button>
      </form>

      <div>
        <h1>{state.name}</h1>
        <h1>{state.password}</h1>
        <h1>{state.acceptedTerms}</h1>
      </div>
    </>
  );
};
