$(document).ready(function () {
            $("#b1").click(function () {
                $("#d1").slideDown()
            })
            $("#b2").click(function () {
                $("#d1").slideUp()
            })
            $("#b3").click(function () {
                $("#d1").slideToggle()
            })
            $("#b4").click(() => {
                $("#d1").stop()
            })
        })