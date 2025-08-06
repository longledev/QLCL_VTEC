$(document).on("hide.bs.collapse show.bs.collapse", ".search-adv", function (event) {
    $(".breadcrumb").find(".collapse-icon").toggleClass("fa-plus fa-minus");
//    $(this).prev().find("span.pull-right.text-muted").toggleClass("expandir fechar"); 
    event.stopPropagation();
});
$(document).on("hide.bs.collapse show.bs.collapse", ".search-advance", function (event) {
    $(".breadcrumb").find(".collapse-icon").toggleClass("fa-caret-down fa-caret-up");
//    $(this).prev().find("span.pull-right.text-muted").toggleClass("expandir fechar"); 
    event.stopPropagation();
});

