import {createRouter, createWebHashHistory, createWebHistory} from "vue-router";
import {ElMessage} from "element-plus";
import {useUserStore} from "@/stores/userStores";

const router = createRouter({
    history: createWebHashHistory(import.meta.env.BASE_URL),
    routes: [
        {
            path: "/",
            name: "index",
            component: () => import("@/views/index.vue"),
        },

        {
            path: "/articles",
            name: "articles",
            component: () => import("@/views/article/articel/ArticleList.vue"),
        },


        ,
        {
            path: "/videos",
            name: "videoIndex",
            component: () => import("@/views/index/index.vue"),
            redirect: "/home",
            children: [
                {
                    path: "/home",
                    name: "home",
                    component: () => import("@/views/home/home.vue"),
                },
                {
                    path: "/follow",
                    name: "follow",
                    component: () => import("@/views/follow/follow.vue"),
                },
                {
                    path: "/me",
                    name: "me",
                    component: () => import("@/views/me/me.vue"),
                },
                {
                    path: "/recommend",
                    name: "recommend",
                    component: () => import("@/views/recommend/recommend.vue"),
                },
                {
                    path: "/submission",
                    name: "submission",
                    component: () => import("@/views/submission/submission.vue"),
                },
                {
                    path: "/sort",
                    name: "sort",
                    component: () => import("@/views/sort/sort.vue"),
                },
                {
                    path: "/search",
                    name: "search",
                    component: () => import("@/views/search/search.vue"),
                },
            ],
        },
        {
            path: "/admin",
            name: "admin",
            component: () => import("@/views/admin/index.vue"),
            redirect: "/admin/user",
            children: [
                {
                    path: "/admin/user",
                    name: "adminUser",
                    component: () => import("@/views/admin/user/user.vue"),
                },
                {
                    path: "/admin/article",
                    name: "adminArticle",
                    component: () => import("@/views/admin/article/article.vue"),
                },
                {
                    path: "/admin/sort",
                    name: "adminSort",
                    component: () => import("@/views/admin/sort/sort.vue"),
                },
                {
                    path: "/admin/video",
                    name: "adminVideo",
                    component: () => import("@/views/admin/video/video.vue"),
                },
            ],
        },
        {
            path: "/login",
            component: () => import("@/views/login.vue"),
        },
        {
            path: "/register",
            component: () => import("@/views/register.vue"),
        },
    ],
});

const whitelisting = ["/login", "/register"];
router.beforeEach((to, from, next) => {
    const userStore = useUserStore();
    if (userStore.getToken() && to.path.includes("/admin")) {
        const user = userStore.getUserInfo();
        if (user.level === 1) {
            next();
        } else {
            ElMessage.error("无权访问后台系统");
            next({path: "/home"});
        }
    }
    if (!whitelisting.includes(to.path) && !userStore.getToken()) {
        next({path: "/login"});
    } else {
        next();
    }
});

export default router;
