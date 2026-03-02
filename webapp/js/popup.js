/** 显示弹窗（父容器id，内容）*/
function popup(elem, str) {
    const popup = document.createElement("div");
    const div = document.getElementById(elem);
    popup.innerText = str;
    popup.className = "fade-notice";

    div.appendChild(popup);
    popup.classList.add("fade-show");
    // 动画结束后自动删除
    setTimeout(() => {
        popup.classList.add("hide");
        setTimeout(() => popup.remove(), 500);
    }, 1500);
}