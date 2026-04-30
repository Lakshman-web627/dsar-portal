import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import axios from 'axios'

export const useAuthStore = defineStore('auth', () => {
  const username = ref(null)
  const password = ref(null)
  const userRole = ref(null)
  const isAuthenticated = ref(false)
  const token = ref(null)

  const login = async (user, pass) => {
    const encoded = btoa(`${user}:${pass}`)
    const token = `Basic ${encoded}`

    try {
      const response = await axios.get('http://localhost:8080/api/auth/me', {
        headers: { 'Authorization': token }
      })

      if (response.data.authenticated) {
        username.value = user
        password.value = pass
        userRole.value = response.data.roles[0]
        isAuthenticated.value = true
        axios.defaults.headers.common['Authorization'] = token
        localStorage.setItem('auth', JSON.stringify({
          username: user,
          password: pass,
          token: token,
          role: response.data.roles[0]
        }))
        return true
      }
    } catch (error) {
      console.error('Login failed:', error)
      return false
    }
  }

  const logout = () => {
    username.value = null
    password.value = null
    userRole.value = null
    isAuthenticated.value = false
    delete axios.defaults.headers.common['Authorization']
    localStorage.removeItem('auth')
  }

  const restoreAuth = () => {
    const saved = localStorage.getItem('auth')
    if (saved) {
      const data = JSON.parse(saved)
      username.value = data.username
      password.value = data.password
      userRole.value = data.role || 'CUSTOMER'
      isAuthenticated.value = true
      axios.defaults.headers.common['Authorization'] = data.token
    }
  }

  return {
    username,
    userRole,
    isAuthenticated,
    login,
    logout,
    restoreAuth
  }
})
