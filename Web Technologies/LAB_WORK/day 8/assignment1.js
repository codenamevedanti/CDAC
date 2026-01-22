process.argv[2] = "10";
function factorial(callback) {
    console.log("The factorial is :", process.argv);
    let fact = 1;
    let num = Number(process.argv[2]);
    for (let i = 1; i <= num; i++) {
        console.log(fact *= i)
    }

}

factorial();