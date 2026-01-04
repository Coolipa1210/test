// router/index.js
import { createRouter, createWebHistory } from "vue-router";

const routes = [
  {
    path: "/login",
    name: "Login",
    component: () => import("@/views/Login.vue"),
    meta: {
      requiresAuth: false,
      title: "登录",
      hideLayout: true,
    },
  },
  {
    path: "/",
    component: () => import("@/components/Layout.vue"),
    redirect: "/home",
    meta: { requiresAuth: true },
    children: [
      {
        path: "home",
        name: "Home",
        component: () => import("@/views/Home.vue"),
        meta: {
          title: "首页",
          icon: "House",
        },
      },
      {
        path: "books",
        name: "Books",
        component: () => import("@/views/book/BookList.vue"),
        meta: {
          title: "图书管理",
          icon: "Reading",
        }
      },
      {
        path: "borrows",
        name: "Borrows",
        component: () => import("@/views/borrow/BorrowList.vue"),
        meta: {
          title: "借阅管理",
          icon: "Collection",
        }
      },
      {
        path: "statistics",
        name: "Statistics",
        redirect: "/statistics/book",
        meta: {
          title: "数据统计",
          icon: "TrendCharts",
        },
        children: [
          {
            path: "book",
            name: "BookStats",
            component: () => import("@/views/statistics/BookStats.vue"),
            meta: {
              title: "图书统计",
              icon: "Reading",
            }
          },
          {
            path: "borrow",
            name: "BorrowStats",
            component: () => import("@/views/statistics/BorrowStats.vue"),
            meta: {
              title: "借阅统计",
              icon: "DataLine",
            }
          },
          {
            path: "ranking",
            name: "Ranking",
            component: () => import("@/views/statistics/Ranking.vue"),
            meta: {
              title: "热门排行",
              icon: "Trophy",
            }
          },
        ]
      },
      {
        path: "profile",
        name: "Profile",
        component: () => import("@/views/user/Profile.vue"),
        meta: {
          title: "个人中心",
          icon: "User",
        }
      },
      {
        path: "users",
        name: "UserManagement",
        component: () => import("@/views/user/UserManagement.vue"),
        meta: {
          title: "用户管理",
          icon: "UserFilled",
          requiresAdmin: true,
        }
      },
    ],
  },
  {
    path: "/:pathMatch(.*)*",
    redirect: "/home",
  },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

// 路由守卫 - 前置过滤器
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem("token");
  let user = {};
  try {
    user = JSON.parse(localStorage.getItem("user") || "{}");
  } catch (e) {
    user = {};
  }
  if (!user || typeof user !== 'object') {
    user = {};
  }
  const userType = Number(user.userType);

  // 1. 设置页面标题
  if (to.meta.title) {
    document.title = `${to.meta.title} - 图书管理系统`;
  }

  // 2. 登录状态检查
  if (to.meta.requiresAuth && !token) {
    // 需要认证但未登录，跳转登录页
    next({
      path: "/login",
      query: { redirect: to.fullPath } // 记录原目标路径
    });
    return;
  }

  // 3. 已登录用户访问登录页，重定向到首页
  if (to.path === "/login" && token) {
    next("/");
    return;
  }

  // 4. 权限检查（管理员页面）
  if (to.meta.requiresAdmin && userType !== 1) {
    next("/home");
    return;
  }

  // 5. 统计页面权限检查（仅管理员可访问）
  if (to.path.startsWith("/statistics") && userType !== 1) {
    next("/home");
    return;
  }

  next();
});

// 路由守卫 - 后置过滤器
router.afterEach((to, from) => {
  // 页面切换后滚动到顶部
  window.scrollTo(0, 0);

  // 开发环境记录路由日志
  if (process.env.NODE_ENV === "development") {
    console.log(`[Router] ${from.path} -> ${to.path}`);
  }
});

// 路由错误处理
router.onError((error) => {
  console.error("[Router Error]", error);
});

export default router;
