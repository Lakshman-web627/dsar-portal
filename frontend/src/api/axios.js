import axios from 'axios'

const instance = axios.create({
  baseURL: 'http://localhost:8080',
  timeout: 5000,
  headers: {
    'Content-Type': 'application/json'
  }
})

// Attach the auth token from localStorage on every request
instance.interceptors.request.use(
  (config) => {
    const saved = localStorage.getItem('auth')
    if (saved) {
      try {
        const data = JSON.parse(saved)
        if (data.token) {
          config.headers['Authorization'] = data.token
        }
      } catch (e) {
        // ignore malformed auth data
      }
    }
    return config
  },
  (error) => Promise.reject(error)
)

export default instance
