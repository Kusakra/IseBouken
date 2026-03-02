function init(){
    refreshMatNum();
    resizeLevelBar();
    hideUpgradeBox();
}

function refreshMatNum(){
    document.getElementById("mtA").innerHTML = mtA;
    document.getElementById("mtB").innerHTML = mtB;
    document.getElementById("mtC").innerHTML = mtC;
}

function hideUpgradeBox(){
    const box = document.querySelector('.upgrade-box');
    box.classList.add('hidden');
    mtA = 0;
    mtB = 0;
    mtC = 0;
    refreshMatNum();
    hideUpgrade();
    resizeLevelBar();
}

function showUpgrade() {
    isUpgrade = true;
    let elems = document.querySelectorAll('.info-lv');
    elems.forEach((elem) => {elem.classList.remove('hidden');});
}

function hideUpgrade() {
    isUpgrade = false;
    let elems = document.querySelectorAll('.info-lv');
    elems.forEach((elem) => {elem.classList.add('hidden');});
}

function resizeLevelBar() {
    const levelBar = document.getElementById('level-bar');
    const fill = document.getElementById('level-bar-fill');
    const width = levelBar.clientWidth;
    if (!isUpgrade) {fill.style.width = width * preM; return;}

    const exp = document.getElementById('exp');
    const nextExp = document.getElementById('nextExp');
    let m = Number(exp.innerText) / Number(nextExp.innerText);
    if (m > 1) m = 1;
    fill.style.width = width * m;
}