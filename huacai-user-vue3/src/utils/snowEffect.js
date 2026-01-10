// src/utils/snowEffect.js
/**
 * 雪花特效工具类
 */
export default class SnowEffect {
    constructor(canvasRef) {
        this.canvas = canvasRef
        this.ctx = this.canvas.getContext('2d')
        this.snowflakes = []
        this.animationId = null
        this.snowCount = 200 // 雪花数量

        this.init()
    }

    // 初始化Canvas和雪花
    init() {
        this.resizeCanvas()
        this.createSnowflakes()
        this.animateSnow()
        window.addEventListener('resize', () => this.resizeCanvas())
    }

    // 适配Canvas尺寸
    resizeCanvas() {
        this.canvas.width = window.innerWidth
        this.canvas.height = window.innerHeight
    }

    // 创建雪花数组
    createSnowflakes() {
        this.snowflakes = []
        for (let i = 0; i < this.snowCount; i++) {
            this.snowflakes.push(this.createSingleSnowflake())
        }
    }

    // 创建单个雪花
    createSingleSnowflake() {
        return {
            x: Math.random() * window.innerWidth,
            y: Math.random() * -window.innerHeight,
            radius: Math.random() * 2 + 2,
            speed: Math.random() * 1.7 + 0.8,
            wind: Math.random() * 0.6 - 0.3,
            opacity: Math.random() * 0.6 + 0.4,
            rotation: Math.random() * 360,
            rotationSpeed: Math.random() * 2.5 - 1.25
        }
    }

    // 绘制雪花
    drawSnowflake(snow) {
        this.ctx.save()
        this.ctx.translate(snow.x, snow.y)
        this.ctx.rotate(snow.rotation * Math.PI / 180)
        this.ctx.globalAlpha = snow.opacity

        this.ctx.beginPath()
        for (let i = 0; i < 6; i++) {
            this.ctx.lineTo(
                snow.radius * Math.cos(i * 60 * Math.PI / 180),
                snow.radius * Math.sin(i * 60 * Math.PI / 180)
            )
            this.ctx.lineTo(
                snow.radius * 0.5 * Math.cos((i * 60 + 30) * Math.PI / 180),
                snow.radius * 0.5 * Math.sin((i * 60 + 30) * Math.PI / 180)
            )
        }
        this.ctx.closePath()
        this.ctx.fillStyle = 'rgba(255, 255, 255, 0.95)'
        this.ctx.fill()
        this.ctx.restore()
    }

    // 更新雪花状态
    updateSnowflake(snow) {
        snow.y += snow.speed
        snow.x += snow.wind + Math.sin(Date.now() / 1800) * 0.4
        snow.rotation += snow.rotationSpeed

        if (snow.y > window.innerHeight) {
            Object.assign(snow, this.createSingleSnowflake())
            snow.y = Math.random() * -80
        }
    }

    // 动画主循环
    animateSnow() {
        this.ctx.clearRect(0, 0, this.canvas.width, this.canvas.height)

        this.snowflakes.forEach(snow => {
            this.updateSnowflake(snow)
            this.drawSnowflake(snow)
        })

        this.animationId = requestAnimationFrame(() => this.animateSnow())
    }

    // 销毁雪花（防止内存泄漏）
    destroy() {
        cancelAnimationFrame(this.animationId)
        window.removeEventListener('resize', () => this.resizeCanvas())
        this.snowflakes = []
    }
}