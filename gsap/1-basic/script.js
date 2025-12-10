// gsap.to("#box1", {
//   x: 1200,
//   duration: 2,
//   delay: 1,
// });

gsap.to("#box2", {
  x: 1500,

  duration: 2,
  delay: 1,
  rotate: 360,
  borderRadius: "50%",
  backgroundColor: "green",
});

// gsap.to("img", {
//   x: 1200,
//   duration: 2,
//   delay: 2,
//   rotate: 360,
// });

gsap.from("h1", {
  opacity: 0,
  duration: 2,
  delay: 1,
  y: 40,
  stagger: 0.5,
});

gsap.to(".wheels img", {
  x: 1000,
  duration: 2,
  delay: 1,
  rotate: 360,
  repeat: -2,
  yoyo: true,
});
