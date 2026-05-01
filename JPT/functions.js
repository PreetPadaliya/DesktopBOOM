// function sayMyName(){
//     console.log("P");
//     console.log("R");
//     console.log("E");
//     console.log("E");
//     console.log("T");
// }
// sayMyName();


// function addTwoNumbers(num1 , num2){
//         console.log(num1+num2);
// }
// addTwoNumbers(9,9)


// function addTwoNumbers(num1 , num2){
//     return  num1 + num2 ;
// }

// const result =  addTwoNumbers(9,9)
// console.log("Result : " + result);

// function loginUserMessage(username){
//     return `${username} just loggedin`
// }

// console.log(loginUserMessage("Preet"));

// function loginUserMessage(username){
//     if(username === undefined){
//         console.log("Plese enter a username: ");
//         return
//     }
//     return `${username} just logged in`
// }
// console.log(loginUserMessage("Preet"));
// console.log(loginUserMessage);

// function calculateCartPrice(...number1){          /// ... here it means rest operator
//     return number1;
// }
// console.log(calculateCartPrice(200,400,500))


// const user = {
//     username : "Preet",
//     price : 199,
// }

// function handleObject(anyobject){
//     console.log(`Username is ${anyobject.username} and Price is ${anyobject.price}`);

// }
// handleObject(user);


const myArray = [100,200,400,900];

function secondValue(getarray) {
        return getarray[1];
}

console.log(secondValue(myArray));
