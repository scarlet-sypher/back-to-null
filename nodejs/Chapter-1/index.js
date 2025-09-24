const functionModule = require("./functions");

console.log(functionModule.add(1, 3));

try {
  console.log("Trying to do something");
  let result = functionModule.divide(1, 0);
  console.log(result);
} catch (error) {
  console.error("Caught the error", error.message);
}
