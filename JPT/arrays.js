// Arrays

const myArr = [0,10,20,30,40,50];
// console.log(myArr[5]);

const myArr2 = new Array(0,1,2,3,4);
// console.log(myArr2[1]);


//methods

// myArr.push(60);
// myArr.push(70);
// myArr.pop();

//myArr.unshift(80); // one value will remove from end and the new value inserts from the start
//myArr.shift(); // removes the first value from start

// const newArray = myArr.join();

// console.log(typeof newArray);
// console.log(myArr);

// slice , splice 

console.log("A",myArr);
const  myn1 = myArr.slice(1,3)
console.log(myn1);
console.log(myArr);


console.log("B",myArr);
const  myn2 = myArr.splice(1,3)
console.log(myn2);
console.log(myArr);

//One more easy example 

let colors = ['red', 'green', 'blue', 'yellow', 'purple'];

// ✅ Using slice() – Create a copy without changing the original array
let sliced = colors.slice(1, 4); // From index 1 to 4 (excluding 4)
console.log(sliced); // ['green', 'blue', 'yellow']
console.log(colors); // ['red', 'green', 'blue', 'yellow', 'purple'] (unchanged)

// ✅ Using splice() – Only remove elements (no addition)
let spliced = colors.splice(1, 2); // Remove 2 elements starting from index 1
console.log(spliced); // ['green', 'blue'] (removed elements)
console.log(colors); // ['red', 'yellow', 'purple'] (modified)

//slice(1, 4) → Created a copy ['green', 'blue', 'yellow'] without modifying the original.
//splice(1, 2) → Removed 'green' and 'blue' from the original array without adding anything.




