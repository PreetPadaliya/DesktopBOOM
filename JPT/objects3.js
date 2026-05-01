const course ={
    name : "JS in Hindi",
    price : 999,
    madeBy : "Preet",
}

// course.madeBy;
// console.log(course.madeBy);

const {madeBy : createdBy} = course;
console.log(createdBy);

