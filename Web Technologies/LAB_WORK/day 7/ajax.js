let myPromise = new Promise(function (myResolve, myReject)
 {
    myResolve("Success!");
});

myPromise.then(
    function (value) 
    {
        console.log("Resolved:", value);
    },
    function (error) {
        console.log("Rejected:", error);
    }
);