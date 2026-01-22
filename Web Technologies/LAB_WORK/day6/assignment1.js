$(document).ready(function () {
    $("#b1").click(function () {
        let text = $("#t1").val();
        $("#div1").text(text).css("font-weight", "bold");
    });

    $("#b2").click(function () {
        let text = $("#t1").val();
        $("#div1").text(text).css("font-style", "italic");
    });
}); 
