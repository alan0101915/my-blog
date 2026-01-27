// utils/Star.js
export default class StarMouse {
    constructor(options = {}) {
        // 默认配置
        this.config = {
            element: null, // 星星鼠标DOM元素
            speed: 0.22, // 优化：提升跟随速度（更跟手）
            size: 24, // 星星大小
            trailLength: 8, // 拖尾长度
            trailSize: 8, // 拖尾粒子大小
            trailContainerId: 'snow-trail-container', // 拖尾容器ID
            colors: [
                '#fff3b9', '#87ffbb', '#ffc2d1', '#d6ffff', '#fff8f9'
            ], // 糖果配色
            ...options
        }

        // 状态管理
        this.position = { x: 0, y: 0 }
        this.targetPosition = { x: 0, y: 0 }
        this.trailParticles = []
        this.animationFrame = null
        this.trailContainer = null
        // 新增：防抖标记（避免高频创建粒子）
        this.isCreatingTrail = false

        // 绑定方法上下文
        this.handleMouseMove = this.handleMouseMove.bind(this)
        this.handleClick = this.handleClick.bind(this)
        this.animate = this.animate.bind(this)
        this.createTrailParticleDebounced = this.createTrailParticleDebounced.bind(this)
    }

    /**
     * 初始化星星鼠标
     * @returns {void}
     */
    init() {
        // 校验必要参数
        if (!this.config.element) {
            console.error('StarMouse: 必须传入element元素')
            return
        }

        // 获取拖尾容器
        this.trailContainer = document.getElementById(this.config.trailContainerId)
        if (!this.trailContainer) {
            console.error(`StarMouse: 未找到拖尾容器 #${this.config.trailContainerId}`)
            return
        }

        // 设置星星基础样式
        this.setBaseStyle()

        // 绑定事件监听
        this.bindEvents()

        // 启动动画循环
        this.animate()
    }

    /**
     * 设置星星鼠标基础样式
     * @private
     * @returns {void}
     */
    setBaseStyle() {
        const el = this.config.element
        el.style.position = 'fixed'
        el.style.top = '0'
        el.style.left = '0'
        el.style.width = `${this.config.size}px`
        el.style.height = `${this.config.size}px`
        // 星星形状（clip-path）
        el.style.clipPath = 'polygon(50% 0%, 61% 35%, 98% 35%, 68% 57%, 79% 91%, 50% 70%, 21% 91%, 32% 57%, 2% 35%, 39% 35%)'
        el.style.background = `radial-gradient(circle at center, #fff689, #ffeb3b)` // 黄色星星
        el.style.boxShadow = `0 0 15px rgba(255, 230, 129, 0.8)`
        el.style.pointerEvents = 'none'
        el.style.zIndex = '9999999'
        // 优化：移除过渡动画（改用requestAnimationFrame纯数值插值，更丝滑）
        el.style.transformOrigin = 'center'
        el.style.opacity = '0.95'
        el.style.display = 'block'
        // 优化：开启硬件加速
        el.style.willChange = 'left, top'
        el.style.transform = 'translateZ(0)'
    }

    /**
     * 绑定事件监听
     * @private
     * @returns {void}
     */
    bindEvents() {
        document.addEventListener('mousemove', this.handleMouseMove)
        document.addEventListener('click', this.handleClick)
    }

    /**
     * 处理鼠标移动事件
     * @private
     * @param {MouseEvent} e - 鼠标事件对象
     * @returns {void}
     */
    handleMouseMove(e) {
        // 更新目标位置
        this.targetPosition.x = e.clientX - this.config.size / 2
        this.targetPosition.y = e.clientY - this.config.size / 2

        // 优化：防抖创建拖尾粒子（避免鼠标快速移动时创建过多粒子）
        this.createTrailParticleDebounced(e.clientX, e.clientY)
    }

    /**
     * 防抖创建拖尾粒子
     * @private
     * @param {number} x - 鼠标X坐标
     * @param {number} y - 鼠标Y坐标
     * @returns {void}
     */
    createTrailParticleDebounced(x, y) {
        if (this.isCreatingTrail) return
        this.isCreatingTrail = true

        this.createTrailParticle(x, y)

        // 控制粒子创建频率（16ms≈60帧，更贴合屏幕刷新率）
        setTimeout(() => {
            this.isCreatingTrail = false
        }, 16)
    }

    /**
     * 创建拖尾粒子
     * @private
     * @param {number} x - 鼠标X坐标
     * @param {number} y - 鼠标Y坐标
     * @returns {void}
     */
    createTrailParticle(x, y) {
        // 限制拖尾长度
        if (this.trailParticles.length >= this.config.trailLength) {
            const oldParticle = this.trailParticles.shift()
            oldParticle?.parentNode?.removeChild(oldParticle)
        }

        // 创建新粒子
        const particle = document.createElement('div')
        const randomColor = this.config.colors[Math.floor(Math.random() * this.config.colors.length)]
        const size = this.config.trailSize - Math.random() * 4

        // 设置粒子样式
        particle.style.position = 'absolute'
        particle.style.width = `${size}px`
        particle.style.height = `${size}px`
        particle.style.borderRadius = '50%'
        particle.style.background = randomColor
        particle.style.left = `${x - size/2}px`
        particle.style.top = `${y - size/2}px`
        particle.style.opacity = '0.8'
        particle.style.pointerEvents = 'none'
        particle.style.filter = `drop-shadow(0 2px 4px rgba(255, 107, 139, 0.3))`
        particle.style.transition = 'opacity 0.6s ease-out, transform 0.6s ease-out' // 优化：ease-out更丝滑
        particle.style.zIndex = '9999998'
        // 优化：粒子开启硬件加速
        particle.style.willChange = 'opacity, transform'
        particle.style.transform = 'translateZ(0)'

        // 添加到容器和数组
        this.trailContainer.appendChild(particle)
        this.trailParticles.push(particle)

        // 粒子消失动画
        setTimeout(() => {
            particle.style.opacity = '0'
            // 优化：粒子移动轨迹更自然（减少随机偏移幅度）
            particle.style.transform = `scale(0.5) translate(${Math.random() * 6 - 3}px, ${Math.random() * 6 - 3}px)`

            // 移除粒子
            setTimeout(() => {
                particle?.parentNode?.removeChild(particle)
                const index = this.trailParticles.indexOf(particle)
                if (index > -1) this.trailParticles.splice(index, 1)
            }, 600) // 优化：缩短移除延迟，配合transition时长
        }, 80) // 优化：缩短初始延迟，粒子出现更及时
    }

    /**
     * 创建爱心粒子（点击效果）
     * @private
     * @param {number} x - 鼠标X坐标
     * @param {number} y - 鼠标Y坐标
     * @returns {void}
     */
    createHeartParticles(x, y) {
        const heartCount = 12; // 每次点击生成12个爱心
        const centerX = x;
        const centerY = y;

        for (let i = 0; i < heartCount; i++) {
            // 创建爱心元素
            const heart = document.createElement('div');

            // 随机属性
            const angle = (i / heartCount) * Math.PI * 2; // 圆周分布
            const distance = 55 + Math.random() * 85; // 扩散距离
            const size = 8 + Math.random() * 6; // 爱心大小
            const color = this.config.colors[Math.floor(Math.random() * this.config.colors.length)];
            const rotation = Math.random() * 360; // 随机旋转角度

            // 计算最终位置
            const finalX = centerX + Math.cos(angle) * distance;
            const finalY = centerY + Math.sin(angle) * distance;

            // 设置爱心样式
            heart.style.position = 'absolute';
            heart.style.width = `${size}px`;
            heart.style.height = `${size}px`;
            heart.style.left = `${centerX}px`;
            heart.style.top = `${centerY}px`;
            heart.style.opacity = '1';
            heart.style.pointerEvents = 'none';
            heart.style.zIndex = '9999998';
            // 优化：使用更丝滑的贝塞尔曲线
            heart.style.transition = `all 0.8s cubic-bezier(0.2, 0.8, 0.2, 1)`;
            // 优化：爱心开启硬件加速
            heart.style.willChange = 'left, top, opacity, transform';
            heart.style.transform = 'translateZ(0)';

            // 爱心形状（使用CSS实现）
            heart.style.background = color;
            heart.style.transform = `rotate(45deg)`;
            heart.style.borderRadius = '50% 50% 0';
            heart.classList.add('heart-particle');

            // 添加到容器
            this.trailContainer.appendChild(heart);

            // 触发动画（延迟一帧确保样式生效）
            setTimeout(() => {
                heart.style.left = `${finalX}px`;
                heart.style.top = `${finalY}px`;
                heart.style.opacity = '0';
                heart.style.transform = `rotate(${rotation}deg) scale(0.5)`;
            }, 10);

            // 动画结束后移除
            setTimeout(() => {
                heart?.parentNode?.removeChild(heart);
            }, 800);
        }
    }

    /**
     * 处理鼠标点击事件
     * @private
     * @param {MouseEvent} e - 鼠标事件对象
     * @returns {void}
     */
    handleClick(e) {
        const el = this.config.element;
        // 轻微的缩放效果作为反馈
        el.style.transform = 'scale(1.1) translateZ(0)'; // 优化：保持硬件加速
        el.style.filter = 'drop-shadow(0 0 15px rgba(255, 243, 185, 0.6))';

        // 生成爱心粒子
        this.createHeartParticles(e.clientX, e.clientY);

        // 恢复原始状态
        setTimeout(() => {
            el.style.transform = 'scale(1) translateZ(0)'; // 优化：保持硬件加速
            el.style.filter = 'drop-shadow(0 4px 12px rgba(255, 243, 185, 0.4))';
        }, 200);
    }

    /**
     * 动画循环（平滑跟随鼠标）
     * @private
     * @returns {void}
     */
    animate() {
        // 优化：增加阻尼系数，让停止时更顺滑（避免抖动）
        const damping = 0.08;
        const dx = this.targetPosition.x - this.position.x;
        const dy = this.targetPosition.y - this.position.y;

        // 距离越近，移动越慢，停止时无抖动
        if (Math.abs(dx) > 0.1 || Math.abs(dy) > 0.1) {
            this.position.x += dx * (this.config.speed + damping);
            this.position.y += dy * (this.config.speed + damping);
        } else {
            this.position.x = this.targetPosition.x;
            this.position.y = this.targetPosition.y;
        }

        // 更新星星位置
        if (this.config.element) {
            this.config.element.style.left = `${this.position.x}px`
            this.config.element.style.top = `${this.position.y}px`
        }

        // 继续动画循环
        this.animationFrame = requestAnimationFrame(this.animate)
    }

    /**
     * 销毁星星鼠标（清理资源）
     * @returns {void}
     */
    destroy() {
        // 取消动画帧
        if (this.animationFrame) {
            cancelAnimationFrame(this.animationFrame)
            this.animationFrame = null
        }

        // 清除所有拖尾粒子
        this.trailParticles.forEach(particle => {
            particle?.parentNode?.removeChild(particle)
        })
        this.trailParticles = []

        // 移除事件监听
        document.removeEventListener('mousemove', this.handleMouseMove)
        document.removeEventListener('click', this.handleClick)

        // 重置星星样式
        if (this.config.element) {
            this.config.element.style.display = 'none'
        }
    }
}