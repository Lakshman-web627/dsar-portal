<template>
  <div id="app" style="display: flex; flex-direction: column; min-height: 100vh">
    <nav v-if="authStore.isAuthenticated" style="background: #333; color: white; padding: 1rem; display: flex; justify-content: space-between; align-items: center">
      <div style="font-size: 1.2rem; font-weight: bold">DSAR Portal</div>
      <div style="display: flex; gap: 1rem; align-items: center">
        <span>{{ authStore.username }} ({{ authStore.userRole }})</span>
        <button @click="logout" style="padding: 0.5rem 1rem; background: #ff6b6b; color: white; border: none; border-radius: 4px; cursor: pointer">
          Logout
        </button>
      </div>
    </nav>
    <main style="flex: 1; padding: 2rem">
      <router-view></router-view>
    </main>
  </div>
</template>

<script setup>
import { useAuthStore } from './store/auth'
import { useRouter } from 'vue-router'
import { onMounted } from 'vue'

const authStore = useAuthStore()
const router = useRouter()

onMounted(() => {
  authStore.restoreAuth()
})

const logout = () => {
  authStore.logout()
  router.push('/login')
}
</script>

<style>
html, body {
  margin: 0;
  padding: 0;
}
</style>
