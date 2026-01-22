 $(document).ready(function () {

            $("#t1").on("input", function () {
                
                let num = parseInt($(this).val()); 
                if (num >= 0) {
                    let factorial = 1;
                    for (let i = 1; i <= num; i++) {
                        factorial *= i;
                    }
                    $("#p1").text("Factorial: " + factorial);
                } else {
                    $("#p1").text("Please enter a non-negative number.");
                }
            });
        });