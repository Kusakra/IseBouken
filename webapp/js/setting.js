// 自动调整游戏画面比例
function resizeGameScreen() {
    const gameScreen = document.querySelector('.game-screen');
    if (!gameScreen) return; // 当前页面没有 game-screen 就跳过

    const w = window.innerWidth * 0.99;
    const h = window.innerHeight * 0.99;
    const ratio = 16 / 9;
    const ratio_now = w / h;

    //最小窗口大小
    if (w < 960 || h < 540) {
        gameScreen.style.height = `540px`;
        gameScreen.style.width = '960px';
    } else {
        if (ratio_now > ratio) {
            gameScreen.style.height = `${h}px`;
            gameScreen.style.width = `${h * ratio}px`;
        }
        else if (ratio_now < ratio) {
            gameScreen.style.width = `${w}px`;
            gameScreen.style.height = `${w / ratio}px`;
        }
    }
}

window.addEventListener('resize', resizeGameScreen);
window.addEventListener('load', resizeGameScreen);
