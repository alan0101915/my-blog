// src/utils/mouse/Snow.js
class SnowMouse {
    constructor() {
        // 100% 匹配原代码的参数，不做任何修改
        this.boneElement = null;
        this.mouseX = 0;
        this.mouseY = 0;
        this.boneX = 0;
        this.boneY = 0;
        this.animationId = null;

        // 原代码的配置参数，完全一致
        this.config = {
            followSpeed: 0.5,
            rotateAmplitude: 10
        };
    }

    // 初始化雪花鼠标
    init(boneElement) {
        if (!boneElement) {
            console.error("请传入雪花鼠标的DOM元素");
            return;
        }

        this.boneElement = boneElement;

        // 原代码的样式，100% 复制
        this.boneElement.style.position = "fixed";
        this.boneElement.style.top = "0";
        this.boneElement.style.left = "0";
        this.boneElement.style.fontSize = "24px";
        this.boneElement.style.pointerEvents = "none";
        this.boneElement.style.zIndex = "1000000";
        this.boneElement.style.transform = "translateZ(0)";
        this.boneElement.style.backfaceVisibility = "hidden";
        this.boneElement.style.willChange = "transform";
        this.boneElement.style.userSelect = "none";
        this.boneElement.style.background = "linear-gradient(135deg, #ffffff 0%, #b3e5fc 50%, #ffffff 100%)";
        this.boneElement.style.webkitBackgroundClip = "text";
        this.boneElement.style.backgroundClip = "text";
        this.boneElement.style.color = "transparent";
        this.boneElement.style.filter = "drop-shadow(0 0 6px rgba(179, 229, 252, 0.9)) drop-shadow(0 0 12px rgba(100, 181, 246, 0.7))";
        this.boneElement.style.transition = "none !important";
        this.boneElement.innerHTML = "<span>❄️</span>";

        // 原代码的初始位置
        this.mouseX = window.innerWidth / 2;
        this.mouseY = window.innerHeight / 2;
        this.boneX = this.mouseX;
        this.boneY = this.mouseY;

        // 绑定原代码的事件
        window.addEventListener("mousemove", this.handleMouseMove.bind(this), { passive: true });
        this.updateBoneCursor();
    }

    // 原代码的鼠标移动监听
    handleMouseMove(e) {
        this.mouseX = e.clientX;
        this.mouseY = e.clientY;
    }

    // 原代码的鼠标更新逻辑，完全一致
    updateBoneCursor() {
        if (!this.boneElement) return;

        this.boneX += (this.mouseX - this.boneX) * this.config.followSpeed;
        this.boneY += (this.mouseY - this.boneY) * this.config.followSpeed;
        const rotate = Math.sin(Date.now() * 0.002) * this.config.rotateAmplitude;

        this.boneElement.style.transform = `translate(${this.boneX}px, ${this.boneY}px) rotate(${rotate}deg) translateZ(0)`;
        this.animationId = requestAnimationFrame(this.updateBoneCursor.bind(this));
    }

    // 原代码的销毁逻辑
    destroy() {
        if (this.animationId) {
            cancelAnimationFrame(this.animationId);
        }
        window.removeEventListener("mousemove", this.handleMouseMove.bind(this));
        this.boneElement = null;
    }
}

export default SnowMouse;