$(document).ready(function () {

    $("#b1").click(function () {
        $("#d1").animate({
            "left": 350,
            "height": 400,
            "opacity": 0.5
        }, 2500)

    })

    $("#b2").click(function () {

        $("#d1").stop();
    })


})