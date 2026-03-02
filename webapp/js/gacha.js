function test_popup(){
    img.src = "images/equips/1.png";
    nameBox.textContent = "武器";
    descBox.textContent = "测试描述";
    popup_el.style.display = 'block';
    pop_bkg.style.display = 'block';
}

/* 卡池ID */
function roll(id, times) {
    fetch('gacha', {
        method: 'POST',
        headers: {'Content-Type': 'application/x-www-form-urlencoded'},
        body: 'btnId=' + id +'&times=' + times
    })
        .then(res => res.json())
        .then(data => {

            if (data.status === "error") {
                popup('gacha', '钻石不够啦...');
                return;
            }
            equipQueue = data;
            showNext();
        });
}

function showNext() {
    if (equipQueue.length === 0) {
        popup_el.style.display = "none";
        pop_bkg.style.display = "none";
        return;
    }

    const item = equipQueue.shift();

    // 赋值
    img.src = "images/equips/" + item.id + ".png";
    nameBox.textContent = item.name;
    descBox.textContent = item.description;

    // 清掉旧动画类名
    pop_bkg.className = "";
    img.className = "";
    nameBox.className = "";
    // 强制 reflow 让动画每次都能触发
    void img.offsetWidth;

    // 添加背景扩散动画
    pop_bkg.classList.add("pop-anim");

    // 稀有度发光
    switch (item.rarity) {
        case "Normal":
            img.classList.add("rarity-normal");
            nameBox.classList.add("rarity-normal-text"); break;
        case "Rare":
            img.classList.add("rarity-rare");
            nameBox.classList.add("rarity-rare-text"); break;
        case "Precious":
            img.classList.add("rarity-precious");
            nameBox.classList.add("rarity-precious-text"); break;
        case "Epic":
            img.classList.add("rarity-epic");
            nameBox.classList.add("rarity-epic-text"); break;
        case "Legendary":
            img.classList.add("rarity-legendary");
            nameBox.classList.add("rarity-legendary-text"); break;
    }

    // 弹窗出现动画
    popup_el.classList.add("popup-appear");
    // 显示
    popup_el.style.display = "flex";
    pop_bkg.style.display = "block";
}

// 点击空白 →关闭当前并展示下一个
document.addEventListener("click", (e) => {
    if (!popup_el.contains(e.target) && !e.target.classList.contains("roll")) {
        popup_el.style.display = "none";
        pop_bkg.style.display = "none";
        showNext();
    }
});