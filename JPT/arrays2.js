const marvelHeros = ["Thor","Spiderman","Ironman"];
const dcHeros = ["Superman","Flash","Batman"];

// marvelHeros.push(dcHeros); 
// console.log(marvelHeros);

const Team = marvelHeros.concat(dcHeros)
console.log(Team);

const newTeam = [...marvelHeros , ...dcHeros]
console.log(newTeam);

const another_array = [1,2,3,4,[5,6],7,[6,7,[8,9]]]
const real_another_array = another_array.flat(Infinity);
console.log(real_another_array);

console.log(Array.isArray("Preet"));
console.log(Array.from("Preet")); // Rightway to write
console.log(Array.from({name :"Preet"})); // Not giving the output

let score1 = 175;
let score2 = 18;
let score3 = 263;

console.log(Array.of(score1,score2,score3));