//メニューの遷移の設定
document.getElementById("hometab").addEventListener("click", function () {
    // 1. form要素を動的に作成
    const form = document.createElement('form');
    form.method = 'POST';
    form.action = 'home'; // 遷移先のURLを指定

    document.body.appendChild(form);
    form.submit();
});
document.getElementById("searchtab").addEventListener("click", function () {
    // 1. form要素を動的に作成
    const form = document.createElement('form');
    form.method = 'POST';
    form.action = 'search'; // 遷移先のURLを指定

    document.body.appendChild(form);
    form.submit();
});
document.getElementById("profiletab").addEventListener("click", function () {
    // 1. form要素を動的に作成
    const form = document.createElement('form');
    form.method = 'POST';
    form.action = 'profile'; // 遷移先のURLを指定

    document.body.appendChild(form);
    form.submit();
});
document.getElementById("logout").addEventListener("click", function () {
    // 1. form要素を動的に作成
    const form = document.createElement('form');
    form.method = 'POST';
    form.action = 'logout'; // 遷移先のURLを指定

    document.body.appendChild(form);
    form.submit();
});