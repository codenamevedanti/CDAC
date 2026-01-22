$(document).ready(function () {
    $("div").load("demo.txt");
    $("button").click(function () {
        $.get("demo.asp", function (data, status) {
            alert("Data: " + data + "\nStatus: " + status);
        });
    });
});