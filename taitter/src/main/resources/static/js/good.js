

function clickBtn(i) {
    let flag = false;
    changeButton(i);

    $.ajax({
        type: "POST",
        url: "updateLikes",
        data: { postId: i },
        dataType: "json",
    })
        .done(function (data) {
            document.querySelector("#id" + i + " #good").innerHTML = data;
        })
        .fail(function () {
            window.location.href = 'index';
        });
    flag = true;
}

function changeButton(i) {
    //ボタンのidセレクタ名を取得する
    let ongood = document.querySelector("#id" + i + " td #on");
    let offgood = document.querySelector("#id" + i + " td #off");

 if (ongood.style.display !== "none") {
        ongood.style.display = "none";
        offgood.style.display = "block";
    } else {
        ongood.style.display = "block";
        offgood.style.display = "none";
    }

}