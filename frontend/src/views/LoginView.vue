<template>
  <div style="max-width: 400px; margin: 3rem auto; padding: 2rem; background: white; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1)">
    <h1 style="text-align: center; margin-bottom: 2rem">DSAR Portal Login</h1>

    <form @submit.prevent="handleLogin">
      <div style="margin-bottom: 1rem">
        <label style="display: block; margin-bottom: 0.5rem; font-weight: 500">Username</label>
        <input
          v-model="username"
          type="text"
          placeholder="customer1, customer2, or admin"
          style="width: 100%; padding: 0.5rem; border: 1px solid #ddd; border-radius: 4px"
        />
      </div>

      <div style="margin-bottom: 1.5rem">
        <label style="display: block; margin-bottom: 0.5rem; font-weight: 500">Password</label>
        <input
          v-model="password"
          type="password"
          placeholder="password (or admin123 for admin)"
          style="width: 100%; padding: 0.5rem; border: 1px solid #ddd; border-radius: 4px"
        />
      </div>

      <button
        type="submit"
        style="width: 100%; padding: 0.75rem; background: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer; font-weight: 500"
      >
        Login
      </button>

      <div v-if="error" style="margin-top: 1rem; padding: 0.75rem; background: #ffebee; color: #c62828; border-radius: 4px">
        {{ error }}
      </div>
    </form>

    <div style="margin-top: 2rem; padding: 1rem; background: #f5f5f5; border-radius: 4px; font-size: 0.9rem">
      <p style="font-weight: 500; margin-bottom: 0.5rem">Demo Credentials:</p>
      <p>👤 <strong>Customer:</strong> customer1 / password</p>
      <p>👤 <strong>Customer:</strong> customer2 / password</p>
      <p>👨‍💼 <strong>Admin:</strong> admin / admin123</p>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '../store/auth'

const username = ref('')
const password = ref('')
const error = ref('')
const router = useRouter()
const authStore = useAuthStore()

const handleLogin = async () => {
  error.value = ''
  const success = await authStore.login(username.value, password.value)

  if (success) {
    router.push(authStore.userRole === 'ADMIN' ? '/admin' : '/customer')
  } else {
    error.value = 'Invalid credentials'
  }
}
</script>
