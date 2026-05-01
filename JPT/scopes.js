// let a = 300

// if(true){
//     let a = 10; 
//     const b = 20;
//     var c = 30;

//     console.log("INNER a :",a);
    
// }

// console.log(a);  error - value declared inside the loop
// console.log(b);  error - value declared inside the loop
// console.log(c);

// console.log(a);


function one(){
    const username = "Preet"

    function two(){
        const website = "youtube"
        console.log(username);
    }
    // console.log(website);  scope is over
  //  two()   
}
//one()

console.log(addone(5));

function addone(num){
    return num + 1;
}

console.log(addtwo(5))        // First see the syntax because its gives an error 
const addtwo = function(num){
    return num + 2;
}
