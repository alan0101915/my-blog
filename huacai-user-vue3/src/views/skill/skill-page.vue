<template>
  <div class="skill-page">
    <!-- 雪花特效Canvas层 -->
    <canvas ref="snowCanvas" class="snow-canvas"></canvas>
    <!-- 雪花鼠标组件 -->
    <div ref="boneElement" class="snow-cursor"></div>

    <!-- 顶部导航栏 -->
    <nav class="nav-bar">
      <div class="nav-container">
        <div class="nav-left">个人简历 | 技能展示</div>
        <div class="nav-right">
          <a href="#" class="nav-item" @click.prevent="toHomePage">主页</a>
          <a href="#" class="nav-item">项目</a>
          <a href="#" class="nav-item">经验</a>
          <a href="#" class="nav-item" @click.prevent="toggleQrModal">联系</a>
          <a href="#" class="nav-item">博客</a>
          <a href="#" class="nav-item active">技能</a>
          <a href="#" class="nav-item">其他</a>
          <span class="theme-toggle">●</span>
        </div>
      </div>
    </nav>

    <!-- 主内容区域 -->
    <main class="main-content">
      <div class="bg-container">
        <!-- 背景遮罩 -->
        <div class="bg-overlay"></div>

        <!-- 技能标题区域 -->
        <div class="skill-header">
          <h1 class="skill-title">
            <span>我的技能栈</span>
            <div class="title-decoration"></div>
          </h1>
          <p class="skill-subtitle">持续学习，不断进阶 💪</p>
        </div>
        <!-- 在技能雷达图容器后添加 -->
        <div class="skills-tag-cloud" style="position: relative; z-index: 2; margin: 40px 0; text-align: center;">
          <h2 class="tag-cloud-title" style="font-size: 28px; color: #fff; margin-bottom: 25px; position: relative; display: inline-block;">
<!--            技术关键词-->
<!--            <div style="width: 60px; height: 3px; background: #ff6b8b; margin: 10px auto 0; border-radius: 2px;"></div>-->
          </h2>
          <div class="tags-container" style="display: flex; flex-wrap: wrap; gap: 12px; justify-content: center; padding: 20px; background: rgba(17, 40, 65, 0.8); border-radius: 15px;">
            <span class="skill-tag" style="padding: 8px 16px; border-radius: 20px; font-size: 14px; background: rgba(179, 229, 252, 0.2); color: #b3e5fc; border: 1px solid rgba(179, 229, 252, 0.3); transition: all 0.3s ease;">Vue3</span>
            <span class="skill-tag" style="padding: 8px 16px; border-radius: 20px; font-size: 14px; background: rgba(179, 229, 252, 0.2); color: #b3e5fc; border: 1px solid rgba(179, 229, 252, 0.3); transition: all 0.3s ease;">JavaScript</span>
            <span class="skill-tag" style="padding: 8px 16px; border-radius: 20px; font-size: 14px; background: rgba(179, 229, 252, 0.2); color: #b3e5fc; border: 1px solid rgba(179, 229, 252, 0.3);transition: all 0.3s ease;">HTML5</span>
            <span class="skill-tag" style="padding: 8px 16px; border-radius: 20px; font-size: 14px; background: rgba(179, 229, 252, 0.2); color: #b3e5fc; border: 1px solid rgba(179, 229, 252, 0.3); transition: all 0.3s ease;">CSS3</span>
            <span class="skill-tag" style="padding: 8px 16px; border-radius: 20px; font-size: 14px; background: rgba(179, 229, 252, 0.2); color: #b3e5fc; border: 1px solid rgba(179, 229, 252, 0.3); transition: all 0.3s ease;">React</span>
            <span class="skill-tag" style="padding: 8px 16px; border-radius: 20px; font-size: 14px; background: rgba(179, 229, 252, 0.2); color: #b3e5fc; border: 1px solid rgba(179, 229, 252, 0.3); transition: all 0.3s ease;">Node.js</span>
            <span class="skill-tag" style="padding: 8px 16px; border-radius: 20px; font-size: 14px; background: rgba(179, 229, 252, 0.2); color: #b3e5fc; border: 1px solid rgba(179, 229, 252, 0.3);transition: all 0.3s ease;">MySQL</span>
            <span class="skill-tag" style="padding: 8px 16px; border-radius: 20px; font-size: 14px; background: rgba(179, 229, 252, 0.2); color: #b3e5fc; border: 1px solid rgba(179, 229, 252, 0.3); transition: all 0.3s ease;">Vite</span>
            <span class="skill-tag" style="padding: 8px 16px; border-radius: 20px; font-size: 14px; background: rgba(179, 229, 252, 0.2); color: #b3e5fc; border: 1px solid rgba(179, 229, 252, 0.3); transition: all 0.3s ease;">Git</span>
            <span class="skill-tag" style="padding: 8px 16px; border-radius: 20px; font-size: 14px; background: rgba(179, 229, 252, 0.2); color: #b3e5fc; border: 1px solid rgba(179, 229, 252, 0.3); transition: all 0.3s ease;">Element Plus</span>
            <span class="skill-tag" style="padding: 8px 16px; border-radius: 20px; font-size: 14px; background: rgba(179, 229, 252, 0.2); color: #b3e5fc; border: 1px solid rgba(179, 229, 252, 0.3); transition: all 0.3s ease;">Docker</span>
            <span class="skill-tag" style="padding: 8px 16px; border-radius: 20px; font-size: 14px; background: rgba(179, 229, 252, 0.2); color: #b3e5fc; border: 1px solid rgba(179, 229, 252, 0.3); transition: all 0.3s ease;">Linux</span>
          </div>
        </div>


        <!-- 技能掌握层级容器（添加flex布局） -->
        <div class="skill-level-container" style="position: relative; z-index: 2; margin: 40px 0;display: flex; flex-wrap: wrap; gap: 20px; justify-content: space-between;">
          <!-- 精通级技能 -->
          <div class="skill-level-card master-level" style="background: rgba(17, 40, 65, 0.9); border-radius: 15px; padding: 20px; margin-bottom: 0; border-left: 4px solid #1dd1a1;width: calc(50% - 10px);">
            <div class="level-header" style="display: flex; align-items: center; gap: 15px; margin-bottom: 15px;">
              <div class="level-badge" style="width: 40px; height: 40px; border-radius: 50%; background: rgba(29, 209, 161, 0.2); display: flex; align-items: center; justify-content: center; font-size: 20px;">🏆</div>
              <h3 class="level-name" style="font-size: 20px; color: #1dd1a1; font-weight: bold;">精通（90%+）</h3>
              <span class="level-desc" style="color: #ccc; font-size: 14px;">核心技能，可独立落地项目</span>
            </div>
            <div class="skill-tags" style="display: flex; flex-wrap: wrap; gap: 12px;">
              <div class="skill-tag-item" style="background: rgba(29, 209, 161, 0.1); padding: 10px 20px; border-radius: 8px; display: flex; align-items: center; gap: 8px;">
                <span style="color: #1dd1a1; font-size: 16px;">★</span>
                <span style="color: #fff; font-size: 14px;">HTML5/CSS3</span>
                <span style="color: #1dd1a1; font-size: 12px;">95%</span>
              </div>
              <div class="skill-tag-item" style="background: rgba(29, 209, 161, 0.1); padding: 10px 20px; border-radius: 8px; display: flex; align-items: center; gap: 8px;">
                <span style="color: #1dd1a1; font-size: 16px;">★</span>
                <span style="color: #fff; font-size: 14px;">Git/NPM/Yarn</span>
                <span style="color: #1dd1a1; font-size: 12px;">90%</span>
              </div>
              <div class="skill-tag-item" style="background: rgba(29, 209, 161, 0.1); padding: 10px 20px; border-radius: 8px; display: flex; align-items: center; gap: 8px;">
                <span style="color: #1dd1a1; font-size: 16px;">★</span>
                <span style="color: #fff; font-size: 14px;">VS Code/IDEA</span>
                <span style="color: #1dd1a1; font-size: 12px;">95%</span>
              </div>
            </div>
          </div>

          <!-- 掌握级技能 -->
          <div class="skill-level-card learn-level" style="background: rgba(17, 40, 65, 0.9); border-radius: 15px; padding: 20px; margin-bottom: 0; border-left: 4px solid #ff8e53;width: calc(50% - 10px);">
            <div class="level-header" style="display: flex; align-items: center; gap: 15px; margin-bottom: 15px;">
              <div class="level-badge" style="width: 40px; height: 40px; border-radius: 50%; background: rgba(255, 142, 83, 0.2); display: flex; align-items: center; justify-content: center; font-size: 20px;">📚</div>
              <h3 class="level-name" style="font-size: 20px; color: #ff8e53; font-weight: bold;">掌握（70%-79%）</h3>
              <span class="level-desc" style="color: #ccc; font-size: 14px;">学习中技能，可完成基础开发</span>
            </div>
            <div class="skill-tags" style="display: flex; flex-wrap: wrap; gap: 12px;">
              <div class="skill-tag-item" style="background: rgba(255, 142, 83, 0.1); padding: 10px 20px; border-radius: 8px; display: flex; align-items: center; gap: 8px;">
                <span style="color: #ff8e53; font-size: 16px;">★</span>
                <span style="color: #fff; font-size: 14px;">TypeScript</span>
                <span style="color: #ff8e53; font-size: 12px;">70%</span>
              </div>
              <div class="skill-tag-item" style="background: rgba(255, 142, 83, 0.1); padding: 10px 20px; border-radius: 8px; display: flex; align-items: center; gap: 8px;">
                <span style="color: #ff8e53; font-size: 16px;">★</span>
                <span style="color: #fff; font-size: 14px;">Spring Boot</span>
                <span style="color: #ff8e53; font-size: 12px;">75%</span>
              </div>
              <div class="skill-tag-item" style="background: rgba(255, 142, 83, 0.1); padding: 10px 20px; border-radius: 8px; display: flex; align-items: center; gap: 8px;">
                <span style="color: #ff8e53; font-size: 16px;">★</span>
                <span style="color: #fff; font-size: 14px;">React + Redux</span>
                <span style="color: #ff8e53; font-size: 12px;">65%</span>
              </div>
            </div>
          </div>
          <!-- 熟练级技能 -->
          <div class="skill-level-card proficient-level" style="background: rgba(17, 40, 65, 0.9); border-radius: 15px; padding: 20px; margin-bottom: 0; border-left: 4px solid #ff6b8b;width: calc(50% - 10px);">
            <div class="level-header" style="display: flex; align-items: center; gap: 15px; margin-bottom: 15px;">
              <div class="level-badge" style="width: 40px; height: 40px; border-radius: 50%; background: rgba(255, 107, 139, 0.2); display: flex; align-items: center; justify-content: center; font-size: 20px;">⭐</div>
              <h3 class="level-name" style="font-size: 20px; color: #ff6b8b; font-weight: bold;">熟练（80%-89%）</h3>
              <span class="level-desc" style="color: #ccc; font-size: 14px;">常用技能，可独立开发功能</span>
            </div>
            <div class="skill-tags" style="display: flex; flex-wrap: wrap; gap: 12px;">
              <div class="skill-tag-item" style="background: rgba(255, 107, 139, 0.1); padding: 10px 20px; border-radius: 8px; display: flex; align-items: center; gap: 8px;">
                <span style="color: #ff6b8b; font-size: 16px;">★</span>
                <span style="color: #fff; font-size: 14px;">JavaScript/ES6+</span>
                <span style="color: #ff6b8b; font-size: 12px;">85%</span>
              </div>
              <div class="skill-tag-item" style="background: rgba(255, 107, 139, 0.1); padding: 10px 20px; border-radius: 8px; display: flex; align-items: center; gap: 8px;">
                <span style="color: #ff6b8b; font-size: 16px;">★</span>
                <span style="color: #fff; font-size: 14px;">Vue3 + Pinia</span>
                <span style="color: #ff6b8b; font-size: 12px;">88%</span>
              </div>
              <div class="skill-tag-item" style="background: rgba(255, 107, 139, 0.1); padding: 10px 20px; border-radius: 8px; display: flex; align-items: center; gap: 8px;">
                <span style="color: #ff6b8b; font-size: 16px;">★</span>
                <span style="color: #fff; font-size: 14px;">Webpack/Vite</span>
                <span style="color: #ff6b8b; font-size: 12px;">80%</span>
              </div>
            </div>
          </div>



          <!-- 了解级技能 -->
          <div class="skill-level-card know-level" style="background: rgba(17, 40, 65, 0.9); border-radius: 15px; padding: 20px; border-left: 4px solid #74c0fc;width: calc(50% - 10px);">
            <div class="level-header" style="display: flex; align-items: center; gap: 15px; margin-bottom: 15px;">
              <div class="level-badge" style="width: 40px; height: 40px; border-radius: 50%; background: rgba(116, 192, 252, 0.2); display: flex; align-items: center; justify-content: center; font-size: 20px;">📖</div>
              <h3 class="level-name" style="font-size: 20px; color: #74c0fc; font-weight: bold;">了解（50%-69%）</h3>
              <span class="level-desc" style="color: #ccc; font-size: 14px;">入门级技能，可配合完成开发</span>
            </div>
            <div class="skill-tags" style="display: flex; flex-wrap: wrap; gap: 12px;">
              <div class="skill-tag-item" style="background: rgba(116, 192, 252, 0.1); padding: 10px 20px; border-radius: 8px; display: flex; align-items: center; gap: 8px;">
                <span style="color: #74c0fc; font-size: 16px;">★</span>
                <span style="color: #fff; font-size: 14px;">MySQL</span>
                <span style="color: #74c0fc; font-size: 12px;">70%</span>
              </div>
              <div class="skill-tag-item" style="background: rgba(116, 192, 252, 0.1); padding: 10px 20px; border-radius: 8px; display: flex; align-items: center; gap: 8px;">
                <span style="color: #74c0fc; font-size: 16px;">★</span>
                <span style="color: #fff; font-size: 14px;">Docker</span>
                <span style="color: #74c0fc; font-size: 12px;">45%</span>
              </div>
              <div class="skill-tag-item" style="background: rgba(116, 192, 252, 0.1); padding: 10px 20px; border-radius: 8px; display: flex; align-items: center; gap: 8px;">
                <span style="color: #74c0fc; font-size: 16px;">★</span>
                <span style="color: #fff; font-size: 14px;">微信小程序/uni-app</span>
                <span style="color: #74c0fc; font-size: 12px;">50%</span>
              </div>
            </div>
          </div>
        </div>

        <!-- 技能雷达图 -->
        <div class="skill-radar-container">
          <h2 class="radar-title">技能雷达图</h2>
          <div class="radar-chart">
            <canvas ref="radarCanvas" width="400" height="400"></canvas>
          </div>
        </div>
        <!-- 技能占比饼状图 -->
        <div class="skill-pie-container">
          <h2 class="pie-title">技能占比分布</h2>
          <div class="pie-chart">
            <canvas ref="pieCanvas" width="400" height="400"></canvas>
          </div>
        </div>
        <!-- 学习规划 -->
        <div class="learning-plan">
          <h3 class="plan-title">学习规划</h3>
          <div class="plan-timeline">
            <div class="plan-item">
              <div class="plan-period">2026 Q1</div>
              <div class="plan-content">
                <span class="plan-status">📚 进行中</span>
                <span class="plan-desc">深入学习React生态，完成1个实战项目</span>
              </div>
            </div>
            <div class="plan-item">
              <div class="plan-period">2026 Q2</div>
              <div class="plan-content">
                <span class="plan-status">🎯 计划中</span>
                <span class="plan-desc">学习微前端架构，掌握qiankun框架</span>
              </div>
            </div>
            <div class="plan-item">
              <div class="plan-period">2026 全年</div>
              <div class="plan-content">
                <span class="plan-status">🌟 长期目标</span>
                <span class="plan-desc">成为全栈开发工程师，掌握云原生部署</span>
              </div>
            </div>
          </div>
        </div>
      </div>
      <!-- 技能卡片容器 -->
      <div class="skills-container">
        <!-- 前端技能模块 -->
        <div class="skill-card">
          <div class="skill-card-header" @click="toggleSkillCard('frontend')">
            <div class="skill-icon">
              <span>🖥️</span>
            </div>
            <h2 class="skill-category">前端开发</h2>
            <div class="toggle-icon" :class="{ rotated: expandedCards.frontend }">+</div>
          </div>
          <div class="skill-card-body" v-show="expandedCards.frontend">
            <!-- 基础技能 -->
            <div class="skill-group">
              <h3 class="skill-group-title">基础技能</h3>
              <div class="skill-items">
                <!-- HTML -->
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">HTML5</span>
                    <span class="skill-status mastered">已掌握</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★★★</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 95%"></div>
                    </div>
                    <span class="percent">95%</span>
                  </div>
                </div>

                <!-- CSS -->
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">CSS3/LESS/SCSS</span>
                    <span class="skill-status mastered">已掌握</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★★☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 90%"></div>
                    </div>
                    <span class="percent">90%</span>
                  </div>
                </div>

                <!-- JavaScript -->
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">JavaScript/ES6+</span>
                    <span class="skill-status mastered">已掌握</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★★☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 85%"></div>
                    </div>
                    <span class="percent">85%</span>
                  </div>
                </div>

                <!-- TypeScript -->
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">TypeScript</span>
                    <span class="skill-status learning">学习中</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★☆☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 70%"></div>
                    </div>
                    <span class="percent">70%</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 框架技能 -->
            <div class="skill-group">
              <h3 class="skill-group-title">框架与库</h3>
              <div class="skill-items">
                <!-- Vue -->
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">Vue3 + Vue Router + Pinia</span>
                    <span class="skill-status mastered">已掌握</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★★☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 88%"></div>
                    </div>
                    <span class="percent">88%</span>
                  </div>
                </div>

                <!-- React -->
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">React + React Router + Redux</span>
                    <span class="skill-status learning">学习中</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★☆☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 65%"></div>
                    </div>
                    <span class="percent">65%</span>
                  </div>
                </div>

                <!-- UI框架 -->

              </div>
            </div>

            <!-- 工程化工具 -->
            <div class="skill-group">
              <h3 class="skill-group-title">工程化与工具</h3>
              <div class="skill-items">
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">Webpack/Vite</span>
                    <span class="skill-status mastered">已掌握</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★★☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 80%"></div>
                    </div>
                    <span class="percent">80%</span>
                  </div>
                </div>
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">Git/NPM/Yarn</span>
                    <span class="skill-status mastered">已掌握</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★★★</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 90%"></div>
                    </div>
                    <span class="percent">90%</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 关联项目 -->
            <div class="related-projects">
              <h3 class="project-title">关联项目</h3>
              <div class="project-cards">
                <div class="project-card" @click="toProjectDetail('blog-frontend')">
                  <div class="project-icon">📝</div>
                  <div class="project-info">
                    <h4 class="project-name">个人博客前台</h4>
                    <p class="project-desc">基于Vue3 + Element Plus开发的响应式博客前台</p>
                    <div class="project-tech">Vue3 / Vite / Pinia</div>
                  </div>
                  <div class="project-arrow">→</div>
                </div>
                <div class="project-card" @click="toProjectDetail('resume-site')">
                  <div class="project-icon">👤</div>
                  <div class="project-info">
                    <h4 class="project-name">个人简历网站</h4>
                    <p class="project-desc">包含雪花特效、交互动画的个性化简历展示网站</p>
                    <div class="project-tech">Vue3 / CSS动画 / Canvas</div>
                  </div>
                  <div class="project-arrow">→</div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 后端技能模块 -->
        <div class="skill-card">
          <div class="skill-card-header" @click="toggleSkillCard('backend')">
            <div class="skill-icon">
              <span>⚙️</span>
            </div>
            <h2 class="skill-category">后端开发</h2>
            <div class="toggle-icon" :class="{ rotated: expandedCards.backend }">+</div>
          </div>
          <div class="skill-card-body" v-show="expandedCards.backend">
            <!-- 框架技能 -->
            <div class="skill-group">
              <h3 class="skill-group-title">后端框架</h3>
              <div class="skill-items">
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">Spring Boot</span>
                    <span class="skill-status learning">学习中</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★☆☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 75%"></div>
                    </div>
                    <span class="percent">75%</span>
                  </div>
                </div>
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">Node.js / Express</span>
                    <span class="skill-status mastered">已掌握</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★★☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 80%"></div>
                    </div>
                    <span class="percent">80%</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 数据库技能 -->
            <div class="skill-group">
              <h3 class="skill-group-title">数据库</h3>
              <div class="skill-items">
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">MySQL</span>
                    <span class="skill-status learning">学习中</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★☆☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 70%"></div>
                    </div>
                    <span class="percent">70%</span>
                  </div>
                </div>
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">Redis</span>
                    <span class="skill-status learning">学习中</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★☆☆☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 50%"></div>
                    </div>
                    <span class="percent">50%</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 部署与运维 -->
            <div class="skill-group">
              <h3 class="skill-group-title">部署与运维</h3>
              <div class="skill-items">
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">Docker</span>
                    <span class="skill-status learning">学习中</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★☆☆☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 45%"></div>
                    </div>
                    <span class="percent">45%</span>
                  </div>
                </div>
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">Nginx</span>
                    <span class="skill-status learning">学习中</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★☆☆☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 55%"></div>
                    </div>
                    <span class="percent">55%</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 关联项目 -->
            <div class="related-projects">
              <h3 class="project-title">关联项目</h3>
              <div class="project-cards">
                <div class="project-card" @click="toProjectDetail('blog-backend')">
                  <div class="project-icon">🔧</div>
                  <div class="project-info">
                    <h4 class="project-name">博客系统后端</h4>
                    <p class="project-desc">基于Spring Boot开发的博客接口服务</p>
                    <div class="project-tech">Spring Boot / MySQL / MyBatis</div>
                  </div>
                  <div class="project-arrow">→</div>
                </div>
              </div>
            </div>
          </div>
        </div>

        <!-- 其他技能模块 -->
        <div class="skill-card">
          <div class="skill-card-header" @click="toggleSkillCard('other')">
            <div class="skill-icon">
              <span>🌟</span>
            </div>
            <h2 class="skill-category">其他技能</h2>
            <div class="toggle-icon" :class="{ rotated: expandedCards.other }">+</div>
          </div>
          <div class="skill-card-body" v-show="expandedCards.other">
            <!-- 其他技能 -->
            <div class="skill-group">
              <h3 class="skill-group-title">跨平台/小程序</h3>
              <div class="skill-items">
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">微信小程序</span>
                    <span class="skill-status learning">学习中</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★☆☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 65%"></div>
                    </div>
                    <span class="percent">65%</span>
                  </div>
                </div>
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">uni-app</span>
                    <span class="skill-status learning">学习中</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★☆☆☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 40%"></div>
                    </div>
                    <span class="percent">40%</span>
                  </div>
                </div>
              </div>
            </div>

            <!-- 工具与软技能 -->
            <div class="skill-group">
              <h3 class="skill-group-title">工具与软技能</h3>
              <div class="skill-items">
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">VS Code/IDEA</span>
                    <span class="skill-status mastered">已掌握</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★★★★</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 95%"></div>
                    </div>
                    <span class="percent">95%</span>
                  </div>
                </div>
                <div class="skill-item">
                  <div class="skill-info">
                    <span class="skill-name">Linux基础</span>
                    <span class="skill-status learning">学习中</span>
                  </div>
                  <div class="skill-rating">
                    <span class="stars">★★☆☆☆</span>
                    <div class="progress-bar">
                      <div class="progress-fill" style="width: 50%"></div>
                    </div>
                    <span class="percent">50%</span>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </main>

    <!-- 优化后的底部栏（带交互效果） -->
    <footer class="custom-footer">
      <div class="footer-top">
        <!-- 最后更新（带悬停高亮） -->
        <div class="update-container">
          <i class="update-icon">📅</i>
          <span class="update-time">最后更新: 2026-01-14</span>
        </div>
        <!-- 社交链接（带图标旋转+文字上移） -->
        <div class="social-links">
          <a href="https://github.com/gaoyuxuan" target="_blank" class="social-link">
            <i class="social-icon">⛄</i>
            <span class="social-text">GitHub: @gaoyuxuan</span>
          </a>
          <a href="https://gitee.com/gaoyuxuan" target="_blank" class="social-link">
            <i class="social-icon">🎿</i>
            <span class="social-text">Gitee: @gaoyuxuan</span>
          </a>
        </div>
      </div>
      <!-- 版权信息（带渐变色动画） -->
      <div class="footer-bottom">
        <p class="copyright-text">© 2026 高宇轩的技术博客 | 保留所有权利</p>
      </div>
    </footer>

    <!-- 回到顶部按钮 -->
    <button class="back-to-top" @click="backToTop">
      <span class="bow-left"></span>
      <span class="bow-right"></span>
      <span class="bow-string"></span>
      <span class="arrow"></span>
      <span class="bow-snow"></span>
    </button>

    <!-- 微信二维码弹窗 -->
    <div class="qr-modal-mask" v-if="showQrModal" @click="closeQrModal">
      <div class="qr-modal-content" @click.stop>
        <button class="qr-modal-close" @click="closeQrModal">×</button>
        <div class="qr-modal-header">
          <h3>扫码添加我的微信</h3>
          <p>备注：技术交流，我会尽快通过~</p>
        </div>
        <div class="qr-modal-body">
          <img
              src="../../assets/images/wechat-qrcode.jpg"
              alt="微信二维码"
              class="qr-modal-img"
              onerror="this.src='https://via.placeholder.com/200/ffffff/0a1929?text=微信二维码'"
          >
        </div>
        <div class="qr-modal-footer">
          <p>也可以通过邮箱联系我：3379435334@qq.com</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { useRouter } from 'vue-router'
import { ref, onMounted, onUnmounted, watch } from 'vue'
import { SnowEffect } from '@/utils'

export default {
  name: 'SkillPage',
  setup() {
    // 路由实例
    const router = useRouter()

    // 跳转首页
    const toHomePage = () => {
      router.push({ name: 'HomePage' }).catch(err => {
        if (!err.message.includes('Avoided redundant navigation')) {
          console.error('跳转首页失败:', err)
        }
      })
    }

    // 跳转项目详情
    const toProjectDetail = (projectId) => {
      console.log('跳转到项目详情:', projectId)
      // router.push({ name: 'ProjectDetail', params: { id: projectId } })
    }

    // 雪花特效
    const snowCanvas = ref(null)
    let snowEffectInstance = null

    // 雪花鼠标
    const boneElement = ref(null)
    let mouseX = 0, mouseY = 0, boneX = 0, boneY = 0, animationId = null
    const config = { followSpeed: 0.5, rotateAmplitude: 10 }

    // 技能卡片展开状态
    const expandedCards = ref({
      frontend: false,
      backend: false,
      other: false
    })

    // 切换技能卡片展开/收起
    const toggleSkillCard = (cardType) => {
      expandedCards.value[cardType] = !expandedCards.value[cardType]
    }

    // 微信二维码弹窗
    const showQrModal = ref(false)
    const toggleQrModal = () => {
      showQrModal.value = !showQrModal.value
      document.body.style.overflow = showQrModal.value ? 'hidden' : ''
    }
    const closeQrModal = () => {
      showQrModal.value = false
      document.body.style.overflow = ''
    }

    // 回到顶部
    const backToTop = () => {
      window.scrollTo({
        top: 0,
        behavior: 'smooth'
      })
    }

    // 技能雷达图
    const radarCanvas = ref(null)
    let radarChartInstance = null

    // 悬浮提示框管理（单例模式，避免重复创建）
    let tooltipElement = null

// 创建/更新提示框
// 创建/更新提示框（修复层级和样式）
    const createTooltip = (text, x, y) => {
      // 如果提示框已存在，更新内容和位置
      if (tooltipElement) {
        tooltipElement.innerText = text
        tooltipElement.style.left = `${x + 10}px`
        tooltipElement.style.top = `${y + 10}px`
        return
      }

      // 首次创建提示框（优化样式，确保可见）
      tooltipElement = document.createElement('div')
      tooltipElement.style.cssText = `
    position: fixed; /* 固定定位，避免滚动偏移 */
    background: rgba(10, 25, 41, 0.95);
    color: #fff;
    font-size: 14px;
    padding: 8px 12px;
    border-radius: 8px;
    border: 1px solid #ff6b8b;
    box-shadow: 0 4px 12px rgba(255, 107, 139, 0.5); /* 增强阴影，更容易看见 */
    pointer-events: none;
    z-index: 99999; /* 提高层级，避免被遮挡 */
    transition: opacity 0.2s ease;
    opacity: 0;
    font-family: "Microsoft YaHei", sans-serif;
    backdrop-filter: blur(2px); /* 增加毛玻璃效果，更醒目 */
  `
      tooltipElement.innerText = text
      // 位置偏移10px，避免遮挡鼠标
      tooltipElement.style.left = `${x + 10}px`
      tooltipElement.style.top = `${y + 10}px`
      document.body.appendChild(tooltipElement)

      // 渐显动画
      setTimeout(() => {
        if (tooltipElement) {
          tooltipElement.style.opacity = '1'
        }
      }, 10)
    }
// 销毁提示框
    const destroyTooltip = () => {
      if (tooltipElement) {
        // 渐隐动画
        tooltipElement.style.opacity = '0'
        setTimeout(() => {
          if (tooltipElement && tooltipElement.parentNode) {
            document.body.removeChild(tooltipElement)
            tooltipElement = null
          }
        }, 200)
      }
    }
    // 存储技能点坐标（用于hover检测）
    const skillPoints = ref([])

// 绘制技能雷达图（修复坐标记录逻辑）
    const drawRadarChart = () => {
      if (!radarCanvas.value) return

      const ctx = radarCanvas.value.getContext('2d')
      let animationProgress = 0
      const animationSpeed = 0.02

      // 技能数据
      const skills = [
        { name: 'HTML/CSS', value: 95, color: '#ff6b8b' },
        { name: 'JavaScript', value: 85, color: '#ff8e53' },
        { name: 'Vue', value: 88, color: '#1dd1a1' },
        { name: 'React', value: 65, color: '#5f27cd' },
        { name: '后端', value: 70, color: '#00d2d3' },
        { name: '数据库', value: 60, color: '#ffa801' },
        { name: '工程化', value: 80, color: '#ff3838' }
      ]

      const centerX = radarCanvas.value.width / 2
      const centerY = radarCanvas.value.height / 2
      const maxRadius = 150
      const numAxes = skills.length
      const angleStep = (Math.PI * 2) / numAxes

      // 动画绘制函数
      const animateDraw = () => {
        ctx.clearRect(0, 0, radarCanvas.value.width, radarCanvas.value.height)

        // 1. 绘制背景网格
        ctx.strokeStyle = 'rgba(255, 255, 255, 0.1)'
        ctx.lineWidth = 1
        for (let i = 0; i <= 5; i++) {
          const radius = (maxRadius / 5) * i
          ctx.beginPath()
          ctx.arc(centerX, centerY, radius, 0, Math.PI * 2)
          ctx.stroke()
        }

        for (let i = 0; i < numAxes; i++) {
          const angle = i * angleStep - Math.PI / 2
          const x = centerX + Math.cos(angle) * maxRadius
          const y = centerY + Math.sin(angle) * maxRadius
          ctx.beginPath()
          ctx.moveTo(centerX, centerY)
          ctx.lineTo(x, y)
          ctx.stroke()

          // 绘制技能名称
          ctx.fillStyle = '#fff'
          ctx.font = '14px Microsoft YaHei'
          ctx.textAlign = 'center'
          ctx.textBaseline = 'middle'
          const textX = centerX + Math.cos(angle) * (maxRadius + 20)
          const textY = centerY + Math.sin(angle) * (maxRadius + 20)
          ctx.fillText(skills[i].name, textX, textY)
        }

        // 2. 绘制技能多边形
        ctx.beginPath()
        for (let i = 0; i < numAxes; i++) {
          const angle = i * angleStep - Math.PI / 2
          const currentValue = (skills[i].value / 100) * animationProgress
          const radius = currentValue * maxRadius
          const x = centerX + Math.cos(angle) * radius
          const y = centerY + Math.sin(angle) * radius
          i === 0 ? ctx.moveTo(x, y) : ctx.lineTo(x, y)
        }
        ctx.closePath()
        const gradient = ctx.createLinearGradient(centerX, 0, centerX, centerY * 2)
        gradient.addColorStop(0, 'rgba(255, 107, 139, 0.2)')
        gradient.addColorStop(1, 'rgba(116, 192, 252, 0.2)')
        ctx.fillStyle = gradient
        ctx.fill()
        ctx.strokeStyle = '#ff6b8b'
        ctx.lineWidth = 2
        ctx.stroke()

        // 3. 绘制技能点 + 实时更新坐标（关键修复：不等待动画完成，实时更新坐标）
        const currentPoints = []
        for (let i = 0; i < numAxes; i++) {
          const angle = i * angleStep - Math.PI / 2
          const currentValue = (skills[i].value / 100) * animationProgress
          const radius = currentValue * maxRadius
          const x = centerX + Math.cos(angle) * radius
          const y = centerY + Math.sin(angle) * radius

          // 绘制技能点
          ctx.beginPath()
          ctx.arc(x, y, 6, 0, Math.PI * 2)
          ctx.fillStyle = skills[i].color
          ctx.fill()
          ctx.strokeStyle = '#fff'
          ctx.lineWidth = 2
          ctx.stroke()

          // 实时记录坐标（无需等待动画完成）
          currentPoints.push({
            x,
            y,
            name: skills[i].name,
            value: skills[i].value
          })
        }

        // 实时更新技能点坐标（关键修复）
        skillPoints.value = currentPoints

        // 4. 动画进度控制
        animationProgress += animationSpeed
        if (animationProgress < 1) {
          requestAnimationFrame(animateDraw)
        } else {
          drawFinalRadarChart()
        }
      }

      // 绘制最终状态
      const drawFinalRadarChart = () => {
        ctx.clearRect(0, 0, radarCanvas.value.width, radarCanvas.value.height)

        // 背景网格
        ctx.strokeStyle = 'rgba(255, 255, 255, 0.1)'
        ctx.lineWidth = 1
        for (let i = 0; i <= 5; i++) {
          const radius = (maxRadius / 5) * i
          ctx.beginPath()
          ctx.arc(centerX, centerY, radius, 0, Math.PI * 2)
          ctx.stroke()
        }

        for (let i = 0; i < numAxes; i++) {
          const angle = i * angleStep - Math.PI / 2
          const x = centerX + Math.cos(angle) * maxRadius
          const y = centerY + Math.sin(angle) * maxRadius
          ctx.beginPath()
          ctx.moveTo(centerX, centerY)
          ctx.lineTo(x, y)
          ctx.stroke()
          ctx.fillStyle = '#fff'
          ctx.font = '14px Microsoft YaHei'
          ctx.textAlign = 'center'
          ctx.textBaseline = 'middle'
          const textX = centerX + Math.cos(angle) * (maxRadius + 20)
          const textY = centerY + Math.sin(angle) * (maxRadius + 20)
          ctx.fillText(skills[i].name, textX, textY)
        }

        // 最终多边形
        ctx.beginPath()
        for (let i = 0; i < numAxes; i++) {
          const angle = i * angleStep - Math.PI / 2
          const value = skills[i].value / 100
          const radius = value * maxRadius
          const x = centerX + Math.cos(angle) * radius
          const y = centerY + Math.sin(angle) * radius
          i === 0 ? ctx.moveTo(x, y) : ctx.lineTo(x, y)
        }
        ctx.closePath()
        const gradient = ctx.createLinearGradient(centerX, 0, centerX, centerY * 2)
        gradient.addColorStop(0, 'rgba(255, 107, 139, 0.2)')
        gradient.addColorStop(1, 'rgba(116, 192, 252, 0.2)')
        ctx.fillStyle = gradient
        ctx.fill()
        ctx.strokeStyle = '#ff6b8b'
        ctx.lineWidth = 2
        ctx.stroke()

        // 最终技能点 + 记录坐标
        const finalPoints = []
        for (let i = 0; i < numAxes; i++) {
          const angle = i * angleStep - Math.PI / 2
          const value = skills[i].value / 100
          const radius = value * maxRadius
          const x = centerX + Math.cos(angle) * radius
          const y = centerY + Math.sin(angle) * radius
          ctx.beginPath()
          ctx.arc(x, y, 6, 0, Math.PI * 2)
          ctx.fillStyle = skills[i].color
          ctx.fill()
          ctx.strokeStyle = '#fff'
          ctx.lineWidth = 2
          ctx.stroke()

          // 记录最终坐标
          finalPoints.push({
            x,
            y,
            name: skills[i].name,
            value: skills[i].value
          })
        }

        // 更新技能点坐标
        skillPoints.value = finalPoints
      }

      // 启动动画
      animateDraw()
    }
// 新增：鼠标轨迹点（雷达图专用）
    const radarCursor = ref(null)
    let radarCursorX = 0
    let radarCursorY = 0
    let cursorAnimationId = null

// 更新雷达图鼠标轨迹
    const updateRadarCursor = () => {
      if (!radarCursor.value) return
      radarCursor.value.style.transform = `translate(${radarCursorX}px, ${radarCursorY}px)`
      cursorAnimationId = requestAnimationFrame(updateRadarCursor)
    }

// 雷达图鼠标移动（单独处理，避免和全局鼠标冲突）
    const handleRadarCursorMove = (e) => {
      const rect = radarCanvas.value.getBoundingClientRect()
      radarCursorX = e.clientX - rect.left
      radarCursorY = e.clientY - rect.top
    }
    // 雪花鼠标更新
    const updateBoneCursor = () => {
      if (!boneElement.value) return
      boneX += (mouseX - boneX) * config.followSpeed
      boneY += (mouseY - boneY) * config.followSpeed
      const rotate = Math.sin(Date.now() * 0.002) * config.rotateAmplitude
      boneElement.value.style.transform = `translate(${boneX}px, ${boneY}px) rotate(${rotate}deg) translateZ(0)`
      animationId = requestAnimationFrame(updateBoneCursor)
    }

    // 鼠标移动监听
    const handleMouseMove = (e) => {
      mouseX = e.clientX
      mouseY = e.clientY
    }

    // 监听窗口大小变化，重新绘制雷达图
    const handleResize = () => {
      drawRadarChart()
    }

    onMounted(() => {
      // 初始化雪花特效
      if (snowCanvas.value) {
        snowEffectInstance = new SnowEffect(snowCanvas.value)
        snowEffectInstance.init()
      }

      // 初始化雪花鼠标
      if (boneElement.value) {
        mouseX = window.innerWidth / 2
        mouseY = window.innerHeight / 2
        boneX = mouseX
        boneY = mouseY
        updateBoneCursor()
      }

      // 初始化雷达图
      drawRadarChart()

      // 事件监听
      window.addEventListener('mousemove', handleMouseMove, { passive: true })
      window.addEventListener('resize', handleResize)
      const radarCanvasEl = radarCanvas.value
      if (radarCanvasEl) {
        // 鼠标移动监听（使用addEventListener，确保事件绑定成功）
        const handleRadarMouseMove = (e) => {
          // 获取canvas元素的位置和尺寸（兼容滚动）
          const rect = radarCanvasEl.getBoundingClientRect()
          // 计算鼠标在canvas内的相对坐标（关键：避免滚动导致偏移）
          const mouseXInCanvas = e.clientX - rect.left
          const mouseYInCanvas = e.clientY - rect.top

          // 遍历技能点，检测碰撞（扩大检测范围到12px，提高触发率）
          let hoveredSkill = null
          skillPoints.value.forEach(skill => {
            const distance = Math.sqrt(
                Math.pow(mouseXInCanvas - skill.x, 2) +
                Math.pow(mouseYInCanvas - skill.y, 2)
            )
            // 技能点半径6px，检测范围扩大到12px，更容易触发
            if (distance < 12) {
              hoveredSkill = skill
            }
          })

          // 显示/隐藏提示框
          if (hoveredSkill) {
            // 显示提示框（使用clientX/clientY，避免滚动偏移）
            createTooltip(
                `${hoveredSkill.name}：${hoveredSkill.value}%`,
                e.clientX,
                e.clientY
            )
          } else {
            // 隐藏提示框
            destroyTooltip()
          }
        }

        // 绑定事件（确保只绑定一次）
        radarCanvasEl.addEventListener('mousemove', handleRadarMouseMove)

        // 鼠标离开canvas时销毁提示框
        radarCanvasEl.addEventListener('mouseleave', () => {
          destroyTooltip()
        })

        // 窗口大小变化时销毁提示框
        window.addEventListener('resize', () => {
          destroyTooltip()
        })

        // 组件卸载时移除事件监听（避免内存泄漏）
        onUnmounted(() => {
          radarCanvasEl.removeEventListener('mousemove', handleRadarMouseMove)
        })
      }
      // 饼图鼠标交互监听
      const pieCanvasEl = pieCanvas.value
      if (pieCanvasEl) {
        const handlePieMouseMove = (e) => {
          const rect = pieCanvasEl.getBoundingClientRect()
          const mouseXInCanvas = e.clientX - rect.left
          const mouseYInCanvas = e.clientY - rect.top

          // 检测是否hover在某个扇区上
          let hoveredCategory = null
          piePoints.value.forEach(point => {
            const distance = Math.sqrt(
                Math.pow(mouseXInCanvas - point.x, 2) +
                Math.pow(mouseYInCanvas - point.y, 2)
            )

            if (distance < 60) { // 检测半径
              hoveredCategory = point
            }
          })

          // 显示/隐藏提示框
          if (hoveredCategory) {
            createTooltip(
                `${hoveredCategory.name}：${hoveredCategory.value}%`,
                e.clientX,
                e.clientY
            )
          } else {
            destroyTooltip()
          }
        }

        // 绑定饼图事件
        pieCanvasEl.addEventListener('mousemove', handlePieMouseMove)
        pieCanvasEl.addEventListener('mouseleave', () => {
          destroyTooltip()
        })

        // 组件卸载时移除监听
        onUnmounted(() => {
          pieCanvasEl.removeEventListener('mousemove', handlePieMouseMove)
        })
      }

      // 更新resize处理
      const handleResize = () => {
        drawRadarChart()
        drawPieChart() // 新增
      }
      window.addEventListener('resize', handleResize)
    })

// 在 radarCanvas 声明后添加
    const pieCanvas = ref(null)
    let pieChartInstance = null
    const piePoints = ref([]) // 存储饼图扇区中心点坐标，用于hover检测

// 绘制技能占比饼状图
    const drawPieChart = () => {
      if (!pieCanvas.value) return

      const ctx = pieCanvas.value.getContext('2d')
      let animationProgress = 0
      const animationSpeed = 0.02

      // 技能分类数据
      const skillCategories = [
        { name: '前端基础', value: 30, color: '#ff6b8b' },
        { name: '前端框架', value: 25, color: '#ff8e53' },
        { name: '后端开发', value: 20, color: '#1dd1a1' },
        { name: '数据库', value: 15, color: '#5f27cd' },
        { name: '工具/其他', value: 10, color: '#00d2d3' }
      ]

      const centerX = pieCanvas.value.width / 2
      const centerY = pieCanvas.value.height / 2
      const radius = 150
      const totalValue = skillCategories.reduce((sum, item) => sum + item.value, 0)

      // 动画绘制函数
      const animateDraw = () => {
        ctx.clearRect(0, 0, pieCanvas.value.width, pieCanvas.value.height)

        let startAngle = -Math.PI / 2 // 从顶部开始
        const currentPoints = [] // 存储当前动画阶段的扇区中心点

        // 绘制饼图
        skillCategories.forEach((category, index) => {
          const ratio = category.value / totalValue * animationProgress
          const endAngle = startAngle + 2 * Math.PI * ratio

          // 绘制扇区
          ctx.beginPath()
          ctx.moveTo(centerX, centerY)
          ctx.arc(centerX, centerY, radius, startAngle, endAngle)
          ctx.closePath()

          // 创建渐变填充
          const gradient = ctx.createRadialGradient(
              centerX, centerY, 0,
              centerX, centerY, radius
          )
          gradient.addColorStop(0, category.color)
          gradient.addColorStop(1, `${category.color}80`) // 半透明
          ctx.fillStyle = gradient
          ctx.fill()

          // 绘制边框
          ctx.strokeStyle = '#0a1929'
          ctx.lineWidth = 2
          ctx.stroke()

          // 计算扇区中心点（用于hover检测和文字标注）
          const midAngle = startAngle + (endAngle - startAngle) / 2
          const pointRadius = radius * 0.7
          const pointX = centerX + Math.cos(midAngle) * pointRadius
          const pointY = centerY + Math.sin(midAngle) * pointRadius

          currentPoints.push({
            x: pointX,
            y: pointY,
            name: category.name,
            value: category.value,
            color: category.color,
            startAngle,
            endAngle
          })

          // 更新起始角度
          startAngle = endAngle
        })

        // 实时更新饼图坐标点
        piePoints.value = currentPoints

        // 绘制中心空白圆
        ctx.beginPath()
        ctx.arc(centerX, centerY, radius * 0.3, 0, Math.PI * 2)
        ctx.fillStyle = '#0a1929'
        ctx.fill()

        // 绘制中心文字
        ctx.fillStyle = '#fff'
        ctx.font = '16px Microsoft YaHei'
        ctx.textAlign = 'center'
        ctx.textBaseline = 'middle'
        ctx.fillText('技能分布', centerX, centerY - 10)
        ctx.font = '12px Microsoft YaHei'
        ctx.fillText(`${Math.round(animationProgress * 100)}%`, centerX, centerY + 10)

        // 动画进度控制
        animationProgress += animationSpeed
        if (animationProgress < 1) {
          requestAnimationFrame(animateDraw)
        } else {
          drawFinalPieChart()
        }
      }

      // 绘制最终状态
      const drawFinalPieChart = () => {
        ctx.clearRect(0, 0, pieCanvas.value.width, pieCanvas.value.height)

        let startAngle = -Math.PI / 2
        const finalPoints = []

        // 绘制最终饼图
        skillCategories.forEach((category, index) => {
          const ratio = category.value / totalValue
          const endAngle = startAngle + 2 * Math.PI * ratio

          // 绘制扇区
          ctx.beginPath()
          ctx.moveTo(centerX, centerY)
          ctx.arc(centerX, centerY, radius, startAngle, endAngle)
          ctx.closePath()

          // 创建渐变填充
          const gradient = ctx.createRadialGradient(
              centerX, centerY, 0,
              centerX, centerY, radius
          )
          gradient.addColorStop(0, category.color)
          gradient.addColorStop(1, `${category.color}80`)
          ctx.fillStyle = gradient
          ctx.fill()

          // 绘制边框
          ctx.strokeStyle = '#0a1929'
          ctx.lineWidth = 2
          ctx.stroke()

          // 计算扇区中心点
          const midAngle = startAngle + (endAngle - startAngle) / 2
          const pointRadius = radius * 0.7
          const pointX = centerX + Math.cos(midAngle) * pointRadius
          const pointY = centerY + Math.sin(midAngle) * pointRadius

          finalPoints.push({
            x: pointX,
            y: pointY,
            name: category.name,
            value: category.value,
            color: category.color,
            startAngle,
            endAngle
          })

          // 绘制分类文字
          const textRadius = radius * 0.85
          const textX = centerX + Math.cos(midAngle) * textRadius
          const textY = centerY + Math.sin(midAngle) * textRadius

          ctx.fillStyle = '#fff'
          ctx.font = '14px Microsoft YaHei'
          ctx.textAlign = 'center'
          ctx.textBaseline = 'middle'
          ctx.fillText(`${category.name} ${category.value}%`, textX, textY)

          // 更新起始角度
          startAngle = endAngle
        })

        // 更新最终坐标点
        piePoints.value = finalPoints

        // 绘制中心空白圆
        ctx.beginPath()
        ctx.arc(centerX, centerY, radius * 0.3, 0, Math.PI * 2)
        ctx.fillStyle = '#0a1929'
        ctx.fill()

        // 绘制中心文字
        ctx.fillStyle = '#fff'
        ctx.font = '16px Microsoft YaHei'
        ctx.textAlign = 'center'
        ctx.textBaseline = 'middle'
        ctx.fillText('技能分布', centerX, centerY - 10)
        ctx.font = '12px Microsoft YaHei'
        ctx.fillText('100%', centerX, centerY + 10)
      }

      // 启动动画
      animateDraw()
    }

    // 监听卡片展开状态变化，添加动画效果
    watch([() => expandedCards.value.frontend, () => expandedCards.value.backend, () => expandedCards.value.other], () => {
      // 可以在这里添加展开/收起的动画逻辑
    })

    return {
      snowCanvas,
      boneElement,
      radarCanvas,
      expandedCards,
      showQrModal,
      pieCanvas,
      toHomePage,
      toProjectDetail,
      toggleSkillCard,
      toggleQrModal,
      closeQrModal,
      backToTop
    }
  }
}
</script>

<style scoped>
/* 全局样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
  font-family: "Microsoft YaHei", sans-serif;
  cursor: none !important;
}

.skill-page {
  width: 100vw;
  min-height: 100vh;
  background-color: #0a1929;
  color: #fff;
  position: relative;
  overflow-x: hidden;
  padding-bottom: 0; /* 移除底部内边距，避免与底部栏重叠 */
}

/* 雪花特效和鼠标样式 - 复用首页样式 */
.snow-canvas {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
  z-index: 0;
  mix-blend-mode: screen;
}

.snow-cursor {
  position: fixed;
  top: 0;
  left: 0;
  font-size: 24px;
  pointer-events: none;
  z-index: 1000000;
  transform: translateZ(0);
  backface-visibility: hidden;
  will-change: transform;
  user-select: none;
  background: linear-gradient(135deg, #ffffff 0%, #b3e5fc 50%, #ffffff 100%);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  filter: drop-shadow(0 0 6px rgba(179, 229, 252, 0.9)) drop-shadow(0 0 12px rgba(100, 181, 246, 0.7));
  transition: none !important;
}
.snow-cursor::after {
  content: "❄️";
  display: block;
  width: 100%;
  height: 100%;
}

/* 导航栏样式 - 复用首页样式 */
.nav-bar {
  width: 100%;
  height: 70px;
  background-color: rgba(10, 25, 41, 0.8);
  position: fixed;
  top: 0;
  left: 0;
  z-index: 100;
  backdrop-filter: blur(5px);
}
.nav-container {
  width: 100%;
  height: 100%;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  max-width: 1400px;
}
.nav-left {
  font-size: 18px;
  font-weight: bold;
  color: #fff;
}
.nav-right {
  display: flex;
  align-items: center;
  gap: 25px;
}
.nav-item {
  color: #ccc;
  text-decoration: none;
  font-size: 14px;
  transition: color 0.3s;
}
.nav-item.active {
  color: #fff;
  font-weight: bold;
}
.nav-item:hover {
  color: #ff6b8b;
}
.theme-toggle {
  font-size: 12px;
  color: #ffd700;
}

/* 主内容区域 */
.main-content {
  padding-top: 100px;
  width: 100%;
  max-width: 1400px;
  margin: 0 auto;
  padding-left: 20px;
  padding-right: 20px;
  position: relative;
  z-index: 1;
  padding-bottom: 80px; /* 给底部栏预留空间 */
}

.bg-container {
  width: 100%;
  position: relative;
  background: url("https://p11-flow-imagex-download-sign.byteimg.com/tos-cn-i-a9rns2rl98/e63f77885b724c568f8e92706557acef.png~tplv-a9rns2rl98-24:720:720.png") no-repeat center center;
  background-size: cover;
  padding: 20px;
  border-radius: 15px;
}

.bg-overlay {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background-color: rgba(10, 25, 41, 0.6);
  border-radius: 15px;
  z-index: 0;
}

/* 技能标题 */
.skill-header {
  text-align: center;
  margin-bottom: 20px;
  position: relative;
  z-index: 2;
}

.skill-title {
  font-size: 28px;
  color: #fff;
  position: relative;
  display: inline-block;
  margin-bottom: 15px;
}

.title-decoration {
  width: 80px;
  height: 4px;
  background: linear-gradient(90deg, #ff6b8b, #74c0fc);
  margin: 10px auto 0;
  border-radius: 2px;
}

.skill-subtitle {
  font-size: 18px;
  color: #f8c687;
  opacity: 0.8;
}

/* 技能卡片容器 */
.skills-container {
  display: flex;
  flex-direction: column;
  gap: 15px;
  margin-bottom: 30px;
  position: relative;
  z-index: 2;
}

/* 技能卡片样式 */
.skill-card {
  background-color: rgba(17, 40, 65, 0.9);
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.2);
  transition: all 0.3s ease;
  border: 1px solid rgba(255, 107, 139, 0.2);
}

.skill-card:hover {
  transform: translateY(-3px);
  box-shadow: 0 10px 25px rgba(255, 107, 139, 0.3);
  border-color: rgba(255, 107, 139, 0.5);
}

/* 技能卡片头部 */
.skill-card-header {
  padding: 10px 15px;
  display: flex;
  align-items: center;
  gap: 15px;
  cursor: none !important;
  background: linear-gradient(90deg, rgba(255, 107, 139, 0.1), rgba(116, 192, 252, 0.1));
}

.skill-icon {
  width: 35px;
  height: 35px;
  border-radius: 50%;
  background-color: rgba(255, 107, 139, 0.2);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  transition: all 0.3s ease;
}

.skill-card-header:hover .skill-icon {
  transform: scale(1.1);
  background-color: rgba(255, 107, 139, 0.3);
}

.skill-category {
  font-size: 16px;
  font-weight: bold;
  color: #fff;
  flex: 1;
}

.toggle-icon {
  font-size: 24px;
  color: #ff6b8b;
  transition: transform 0.3s ease;
  user-select: none;
}

.toggle-icon.rotated {
  transform: rotate(45deg);
}

/* 技能卡片内容 */
.skill-card-body {
  padding: 15px;
  animation: fadeIn 0.5s ease;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(10px); }
  to { opacity: 1; transform: translateY(0); }
}

/* 技能组 */
.skill-group {
  margin-bottom: 30px;
}

.skill-group-title {
  font-size: 18px;
  color: #74c0fc;
  margin-bottom: 15px;
  padding-bottom: 8px;
  border-bottom: 1px solid rgba(116, 192, 252, 0.2);
}

/* 技能项 */
.skill-items {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.skill-item {
  display: flex;
  flex-direction: column;
  gap: 8px;
  padding: 10px;
  border-radius: 8px;
  background-color: rgba(10, 25, 41, 0.5);
  transition: all 0.2s ease;
}

.skill-item:hover {
  background-color: rgba(10, 25, 41, 0.7);
  transform: translateX(5px);
}

.skill-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.skill-name {
  font-size: 12px;
  font-weight: 500;
  color: #fff;
}

.skill-status {
  padding: 3px 10px;
  border-radius: 12px;
  font-size: 10px;
  font-weight: bold;
}

.skill-status.mastered {
  background-color: rgba(29, 209, 161, 0.2);
  color: #1dd1a1;
  border: 1px solid #1dd1a1;
}

.skill-status.learning {
  background-color: rgba(255, 142, 83, 0.2);
  color: #ff8e53;
  border: 1px solid #ff8e53;
}

/* 技能评分 */
.skill-rating {
  display: flex;
  align-items: center;
  gap: 15px;
}

.stars {
  font-size: 16px;
  color: #ffd700;
  min-width: 85px;
}

.progress-bar {
  flex: 1;
  height: 6px;
  background-color: rgba(255, 255, 255, 0.1);
  border-radius: 4px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background: linear-gradient(90deg, #ff6b8b, #74c0fc);
  border-radius: 4px;
  transition: width 1s ease;
}

.percent {
  font-size: 10px;
  color: #ccc;
  min-width: 40px;
  text-align: right;
}

/* 关联项目 */
.related-projects {
  margin-top: 30px;
  padding-top: 20px;
  border-top: 1px solid rgba(255, 107, 139, 0.2);
}

.project-title {
  font-size: 18px;
  color: #74c0fc;
  margin-bottom: 15px;
}

.project-cards {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.project-card {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 15px;
  background-color: rgba(10, 25, 41, 0.5);
  border-radius: 10px;
  cursor: none !important;
  transition: all 0.3s ease;
  border-left: 3px solid transparent;
}

.project-card:hover {
  background-color: rgba(10, 25, 41, 0.7);
  transform: translateX(5px);
  border-left-color: #ff6b8b;
}

.project-icon {
  width: 30px;
  height: 30px;
  border-radius: 50%;
  background-color: rgba(255, 107, 139, 0.2);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
  flex-shrink: 0;
}

.project-info {
  flex: 1;
}

.project-name {
  font-size: 16px;
  font-weight: bold;
  color: #fff;
  margin-bottom: 5px;
}

.project-desc {
  font-size: 14px;
  color: #ccc;
  margin-bottom: 5px;
  line-height: 1.4;
}

.project-tech {
  font-size: 12px;
  color: #f8c687;
  opacity: 0.8;
}

.project-arrow {
  font-size: 20px;
  color: #ff6b8b;
  transition: transform 0.3s ease;
  opacity: 0.7;
}

.project-card:hover .project-arrow {
  transform: translateX(5px);
  opacity: 1;
}
/* 学习规划样式 */
.learning-plan {
  margin-top: 30px;
  padding-top: 20px;
  border-top: 1px solid rgba(255, 107, 139, 0.2);
}
.plan-title {
  font-size: 18px;
  color: #74c0fc;
  margin-bottom: 15px;
}
.plan-timeline {
  display: flex;
  flex-direction: column;
  gap: 12px;
  position: relative;
  padding-left: 20px;
}
.plan-timeline::before {
  content: "";
  position: absolute;
  left: 6px;
  top: 0;
  bottom: 0;
  width: 1px;
  background: linear-gradient(to bottom, #ff6b8b, #74c0fc);
}
.plan-item {
  display: flex;
  gap: 10px;
  position: relative;
}
.plan-item::before {
  content: "";
  position: absolute;
  left: -24px;
  top: 6px;
  width: 10px;
  height: 10px;
  border-radius: 50%;
  background: #ff6b8b;
  box-shadow: 0 0 0 2px rgba(255, 107, 139, 0.3);
}
.plan-period {
  font-size: 12px;
  color: #f8c687;
  font-weight: bold;
  min-width: 80px;
}
.plan-content {
  display: flex;
  flex-direction: column;
  gap: 4px;
}
.plan-status {
  font-size: 11px;
  padding: 2px 8px;
  border-radius: 8px;
  display: inline-block;
  margin-bottom: 4px;
}
.plan-status.planing {
  background: rgba(116, 192, 252, 0.2);
  color: #74c0fc;
}
.plan-status.ongoing {
  background: rgba(255, 142, 83, 0.2);
  color: #ff8e53;
}
.plan-status.long-term {
  background: rgba(29, 209, 161, 0.2);
  color: #1dd1a1;
}
.plan-desc {
  font-size: 13px;
  color: #ccc;
}
/* 技能雷达图 */
.skill-radar-container {
  text-align: center;
  margin-top: 60px;
  position: relative;
  z-index: 2;
}

.radar-title {
  font-size: 28px;
  color: #fff;
  margin-bottom: 25px;
  display: inline-block;
  position: relative;
}

.radar-title::after {
  content: "";
  position: absolute;
  bottom: -8px;
  left: 50%;
  transform: translateX(-50%);
  width: 60px;
  height: 3px;
  background-color: #ff6b8b;
  border-radius: 2px;
}

.radar-chart {
  display: flex;
  justify-content: center;
  padding: 20px;
  background-color: rgba(17, 40, 65, 0.8);
  border-radius: 15px;
  max-width: 400px;
  height: auto;
  margin: 0 auto;
  box-shadow: 0 5px 20px rgba(0, 0, 0, 0.2);
}

/* 回到顶部按钮 - 复用首页样式 */
.back-to-top {
  position: fixed;
  right: 20px;
  bottom: 80px;
  width: 35px;
  height: 45px;
  z-index: 999999;
  background: transparent !important;
  border: none;
  cursor: none !important;
  display: flex !important;
  align-items: center;
  justify-content: center;
  pointer-events: auto;
  color: transparent;
  font-size: 0;
}

.back-to-top .bow-left {
  position: absolute;
  top: 8px;
  left: 4px;
  width: 25px;
  height: 25px;
  border: 2px solid #74c0fc;
  border-radius: 50%;
  border-bottom: none;
  border-left: none;
  transform: rotate(-45deg);
  background: transparent;
  display: block !important;
}

.back-to-top .bow-right {
  position: absolute;
  top: 8px;
  right: 4px;
  width: 25px;
  height: 25px;
  border: 2px solid #74c0fc;
  border-radius: 50%;
  border-bottom: none;
  border-right: none;
  transform: rotate(45deg);
  background: transparent;
  display: block !important;
}

.back-to-top .bow-string {
  position: absolute;
  left: 50%;
  top: 8px;
  bottom: 8px;
  width: 1px;
  background: #74c0fc;
  transform: translateX(-50%);
  display: block !important;
}

.back-to-top .arrow {
  position: absolute;
  left: 50%;
  bottom: 12px;
  transform: translateX(-50%);
  width: 2px;
  height: 30px;
  background: #74c0fc;
  display: block !important;
}

.back-to-top .arrow::before {
  content: "";
  position: absolute;
  top: 0;
  left: 50%;
  transform: translateX(-50%) rotate(45deg);
  width: 5px;
  height: 5px;
  border-top: 2px solid #74c0fc;
  border-left: 2px solid #74c0fc;
  background: transparent;
}

.back-to-top .arrow::after {
  content: "❅";
  position: absolute;
  left: calc(50% - 5px);
  bottom: -4px;
  width: 7px;
  height: 7px;
  font-size: 14px;
  color: #74c0fc;
  text-align: center;
  line-height: 7px;
  filter: drop-shadow(0 0 2px rgba(116, 192, 252, 0.9));
  display: block !important;
  opacity: 1 !important;
}

.back-to-top:active .arrow {
  transform: translateX(-50%) translateY(-30px);
}

/* 二维码弹窗 - 复用首页样式 */
.qr-modal-mask {
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  background-color: rgba(10, 25, 41, 0.85);
  backdrop-filter: blur(8px);
  z-index: 999999;
  display: flex;
  align-items: center;
  justify-content: center;
  animation: fadeIn 0.3s ease;
}

.qr-modal-content {
  background-color: rgba(17, 40, 65, 0.95);
  border-radius: 15px;
  padding: 30px;
  width: 100%;
  max-width: 320px;
  border: 2px solid #ff6b8b;
  box-shadow: 0 10px 30px rgba(255, 107, 139, 0.4);
  animation: scaleIn 0.3s ease;
  position: relative;
}

.qr-modal-close {
  position: absolute;
  top: 15px;
  right: 15px;
  background: transparent;
  border: none;
  color: #ccc;
  font-size: 24px;
  transition: all 0.2s ease;
  width: 30px;
  height: 30px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.qr-modal-close:hover {
  color: #ff6b8b;
  transform: scale(1.1);
}

.qr-modal-header {
  text-align: center;
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid rgba(255, 107, 139, 0.2);
}

.qr-modal-header h3 {
  font-size: 20px;
  color: #fff;
  margin-bottom: 5px;
}

.qr-modal-header p {
  font-size: 14px;
  color: #f8c687;
}

.qr-modal-body {
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}

.qr-modal-img {
  width: 200px;
  height: 200px;
  border-radius: 10px;
  border: 2px solid #ff6b8b;
  box-shadow: 0 4px 12px rgba(255, 107, 139, 0.3);
}

.qr-modal-footer {
  text-align: center;
  padding-top: 15px;
  border-top: 1px solid rgba(255, 107, 139, 0.2);
}

.qr-modal-footer p {
  font-size: 14px;
  color: #ccc;
  line-height: 1.6;
}
.skill-level-card {
  transition: all 0.3s ease;
}
.skill-level-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 25px rgba(0,0,0,0.2);
}
.skill-tag-item {
  transition: all 0.2s ease;
}
.skill-tag-item:hover {
  transform: scale(1.05);
  box-shadow: 0 5px 10px rgba(0,0,0,0.1);
}
.skill-tag:hover {
  transform: scale(1.1);
  box-shadow: 0 5px 15px rgba(0,0,0,0.2);
}
/* 技能占比饼状图 */
.skill-pie-container {
  text-align: center;
  margin-top: 60px;
  position: relative;
  z-index: 2;
}

.pie-title {
  font-size: 28px;
  color: #fff;
  margin-bottom: 25px;
  display: inline-block;
  position: relative;
}

.pie-title::after {
  content: "";
  position: absolute;
  bottom: -8px;
  left: 50%;
  transform: translateX(-50%);
  width: 60px;
  height: 3px;
  background-color: #1dd1a1;
  border-radius: 2px;
}

.pie-chart {
  display: flex;
  justify-content: center;
  padding: 20px;
  background-color: rgba(17, 40, 65, 0.8);
  border-radius: 15px;
  max-width: 400px;
  height: auto;
  margin: 0 auto;
  box-shadow: 0 5px 20px rgba(0, 0, 0, 0.2);
}

/* 响应式适配 */
@media (max-width: 768px) {
  .pie-chart {
    max-width: 100%;
    padding: 10px;
  }

  .pie-chart canvas {
    width: 100% !important;
    height: auto !important;
    max-width: 400px;
  }
}
/* 优化后的底部栏样式（带交互效果） */
.custom-footer {
  width: 100%;
  background-color: #0a1929;
  border-top: 1px solid rgba(255, 107, 139, 0.3);
  padding: 15px 20px;
  position: relative;
  z-index: 2;
  transition: all 0.3s ease;
}

/* 顶部区域 */
.footer-top {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
  padding-bottom: 10px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

/* 最后更新容器 - 悬停高亮 */
.update-container {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 5px 10px;
  border-radius: 6px;
  transition: all 0.3s ease;
}
.update-container:hover {
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.15), rgba(116, 192, 252, 0.15));
  transform: translateY(-2px);
}
.update-icon {
  font-size: 16px;
  color: #f8c687;
  transition: transform 0.3s ease;
}
.update-container:hover .update-icon {
  transform: rotate(15deg);
}
.update-time {
  color: #f8c687;
  font-size: 14px;
  transition: color 0.3s ease;
}
.update-container:hover .update-time {
  color: #fff;
}
/* 添加技能等级响应式样式，确保小屏幕下自动变成单列 */
@media (max-width: 768px) {
  .skill-level-container {
    flex-direction: column;
  }
  .skill-level-card {
    width: 100% !important;
    margin-bottom: 20px !important;
  }
}
/* 社交链接 - 图标旋转+文字上移 */
.social-links {
  display: flex;
  gap: 20px;
}
.social-link {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #e0f7ff;
  text-decoration: none;
  font-size: 14px;
  padding: 5px 10px;
  border-radius: 6px;
  transition: all 0.3s ease;
}
.social-link:hover {
  color: #b3e5fc;
  background: linear-gradient(135deg, rgba(255, 107, 139, 0.15), rgba(116, 192, 252, 0.15));
  transform: translateY(-3px);
}
.social-icon {
  font-size: 16px;
  transition: transform 0.3s ease;
}
.social-link:hover .social-icon {
  transform: rotate(360deg); /* 旋转动画 */
}
.social-text {
  transition: transform 0.3s ease;
}
.social-link:hover .social-text {
  transform: translateY(-2px); /* 文字上移 */
}

/* 底部版权 - 渐变色动画 */
.footer-bottom {
  text-align: center;
  font-size: 12px;
  color: #ccc;
}
.copyright-text {
  background: linear-gradient(90deg, #ff6b8b, #74c0fc, #ffd700);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
  background-size: 200% auto;
  animation: gradientShift 3s ease infinite;
}
@keyframes gradientShift {
  0% { background-position: 0% 50%; }
  50% { background-position: 100% 50%; }
  100% { background-position: 0% 50%; }
}

/* 响应式适配 */
@media (max-width: 768px) {
  .skill-title {
    font-size: 28px;
  }

  .skill-card-header {
    padding: 15px 20px;
  }

  .skill-card-body {
    padding: 20px;
  }

  .radar-chart {
    max-width: 100%;
    padding: 10px;
  }

  .radar-chart canvas {
    width: 100% !important;
    height: auto !important;
    max-width: 400px;
  }

  /* 底部栏响应式 */
  .footer-top {
    flex-direction: column;
    gap: 10px;
    text-align: center;
  }
}

@media (max-width: 576px) {
  .main-content {
    padding-top: 80px;
    padding-left: 10px;
    padding-right: 10px;
  }

  .bg-container {
    padding: 10px;
  }

  .skill-category {
    font-size: 18px;
  }

  .skill-name {
    font-size: 14px;
  }

  .stars {
    font-size: 14px;
    min-width: 75px;
  }

  .project-name {
    font-size: 14px;
  }

  .project-desc {
    font-size: 12px;
  }

  /* 底部栏响应式 */
  .social-links {
    flex-direction: column;
    gap: 8px;
  }
}
</style>