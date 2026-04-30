import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '../store/auth'
import LoginView from '../views/LoginView.vue'
import CustomerDashboard from '../views/CustomerDashboard.vue'
import AdminDashboard from '../views/AdminDashboard.vue'

const routes = [
  { path: '/', redirect: '/login' },
  { path: '/login', component: LoginView, meta: { requiresAuth: false } },
  { path: '/customer', component: CustomerDashboard, meta: { requiresAuth: true, roles: ['CUSTOMER'] } },
  { path: '/admin', component: AdminDashboard, meta: { requiresAuth: true, roles: ['ADMIN'] } }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const authStore = useAuthStore()

  if (to.meta.requiresAuth) {
    if (!authStore.isAuthenticated) {
      next('/login')
    } else if (to.meta.roles && !to.meta.roles.includes(authStore.userRole)) {
      next('/login')
    } else {
      next()
    }
  } else {
    next()
  }
})

export default router
