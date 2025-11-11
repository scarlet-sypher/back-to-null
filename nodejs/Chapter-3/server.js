import http from "http";

const PORT = 5000;
// const server = http.createServer((req, res) => {
//   res.writeHead(200, {
//     "content-type": "text/plain",
//   });

//   res.end("Hey, this is working");
// });

const server = http.createServer((req, res) => {
  // use req.url (not res.url)
  if (req.url === "/") {
    res.writeHead(200, {
      "Content-Type": "text/plain",
    });
    res.end("Hey, this is the Home Page");
  } else if (req.url === "/about") {
    res.writeHead(200, {
      "Content-Type": "text/plain",
    });
    res.end("Welcome to the About Page — learn more about us here!");
  } else if (req.url === "/contact") {
    res.writeHead(200, {
      "Content-Type": "text/plain",
    });
    res.end("This is the Contact Page — reach out to us anytime ");
  } else {
    res.writeHead(404, {
      "Content-Type": "text/plain",
    });
    res.end("404 Not Found — Oops! The page you’re looking for doesn’t exist ");
  }
});

server.listen(PORT, () => {
  console.log("The server is running on port ", PORT);
});
