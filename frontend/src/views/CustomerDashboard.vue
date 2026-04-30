<template>
  <div>
    <h1 style="margin-bottom: 2rem">Customer Dashboard</h1>

    <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 2rem; margin-bottom: 2rem">
      <!-- Submit New Request -->
      <div style="padding: 2rem; background: white; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1)">
        <h2 style="margin-bottom: 1rem">Submit New Request</h2>
        <form @submit.prevent="submitRequest">
          <div style="margin-bottom: 1rem">
            <label style="display: block; margin-bottom: 0.5rem; font-weight: 500">Request Type</label>
            <select v-model="form.type" style="width: 100%; padding: 0.5rem; border: 1px solid #ddd; border-radius: 4px">
              <option value="ACCESS">Access My Data</option>
              <option value="DELETE">Delete My Data</option>
              <option value="CORRECT">Correct My Data</option>
            </select>
          </div>

          <div style="margin-bottom: 1rem">
            <label style="display: block; margin-bottom: 0.5rem; font-weight: 500">Description</label>
            <textarea
              v-model="form.description"
              placeholder="Provide details about your request..."
              style="width: 100%; padding: 0.5rem; border: 1px solid #ddd; border-radius: 4px; min-height: 100px"
            ></textarea>
          </div>

          <button
            type="submit"
            style="width: 100%; padding: 0.75rem; background: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer; font-weight: 500"
          >
            Submit Request
          </button>

          <div v-if="submitMessage" style="margin-top: 1rem; padding: 0.75rem; background: #e8f5e9; color: #2e7d32; border-radius: 4px">
            {{ submitMessage }}
          </div>
        </form>
      </div>

      <!-- Statistics -->
      <div style="padding: 2rem; background: white; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1)">
        <h2 style="margin-bottom: 1rem">Request Statistics</h2>
        <div style="display: grid; gap: 1rem">
          <div style="padding: 1rem; background: #f5f5f5; border-radius: 4px">
            <div style="font-size: 0.9rem; color: #666">Total Requests</div>
            <div style="font-size: 1.5rem; font-weight: bold">{{ requests.length }}</div>
          </div>
          <div style="padding: 1rem; background: #fff3e0; border-radius: 4px">
            <div style="font-size: 0.9rem; color: #666">Pending</div>
            <div style="font-size: 1.5rem; font-weight: bold">{{ getPendingCount() }}</div>
          </div>
          <div style="padding: 1rem; background: #e3f2fd; border-radius: 4px">
            <div style="font-size: 0.9rem; color: #666">In Progress</div>
            <div style="font-size: 1.5rem; font-weight: bold">{{ getInProgressCount() }}</div>
          </div>
          <div style="padding: 1rem; background: #f3e5f5; border-radius: 4px">
            <div style="font-size: 0.9rem; color: #666">Completed</div>
            <div style="font-size: 1.5rem; font-weight: bold">{{ getCompletedCount() }}</div>
          </div>
        </div>
      </div>
    </div>

    <!-- Requests Table -->
    <div style="padding: 2rem; background: white; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1)">
      <h2 style="margin-bottom: 1rem">My Requests</h2>
      <table style="width: 100%; border-collapse: collapse">
        <thead>
          <tr style="border-bottom: 2px solid #ddd">
            <th style="padding: 0.75rem; text-align: left">ID</th>
            <th style="padding: 0.75rem; text-align: left">Type</th>
            <th style="padding: 0.75rem; text-align: left">Status</th>
            <th style="padding: 0.75rem; text-align: left">Date</th>
            <th style="padding: 0.75rem; text-align: left">Admin Notes</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="req in requests" :key="req.id" style="border-bottom: 1px solid #eee; hover: {background: #f5f5f5}">
            <td style="padding: 0.75rem">{{ req.id }}</td>
            <td style="padding: 0.75rem"><span style="background: #e3f2fd; padding: 0.25rem 0.5rem; border-radius: 4px">{{ req.type }}</span></td>
            <td style="padding: 0.75rem">
              <span :style="getStatusStyle(req.status)">{{ req.status }}</span>
            </td>
            <td style="padding: 0.75rem">{{ formatDate(req.requestDate) }}</td>
            <td style="padding: 0.75rem">{{ req.adminNotes || '-' }}</td>
          </tr>
        </tbody>
      </table>
      <div v-if="requests.length === 0" style="text-align: center; padding: 2rem; color: #999">
        No requests yet. Submit one above!
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from '../api/axios'

const form = ref({ type: 'ACCESS', description: '' })
const requests = ref([])
const submitMessage = ref('')

const submitRequest = async () => {
  try {
    await axios.post('/api/requests', form.value)
    submitMessage.value = 'Request submitted successfully!'
    form.value = { type: 'ACCESS', description: '' }
    loadRequests()
    setTimeout(() => submitMessage.value = '', 3000)
  } catch (error) {
    console.error('Failed to submit request:', error)
  }
}

const loadRequests = async () => {
  try {
    const response = await axios.get('/api/requests')
    requests.value = response.data
  } catch (error) {
    console.error('Failed to load requests:', error)
  }
}

const getPendingCount = () => requests.value.filter(r => r.status === 'PENDING').length
const getInProgressCount = () => requests.value.filter(r => r.status === 'IN_PROGRESS').length
const getCompletedCount = () => requests.value.filter(r => r.status === 'COMPLETED' || r.status === 'REJECTED').length

const getStatusStyle = (status) => {
  const base = 'padding: 0.25rem 0.5rem; border-radius: 4px; font-size: 0.85rem; font-weight: 500'
  if (status === 'PENDING') return base + '; background: #fff3e0; color: #e65100'
  if (status === 'IN_PROGRESS') return base + '; background: #e3f2fd; color: #1565c0'
  if (status === 'COMPLETED') return base + '; background: #e8f5e9; color: #2e7d32'
  if (status === 'REJECTED') return base + '; background: #ffebee; color: #c62828'
  return base
}

const formatDate = (date) => {
  if (!date) return '-'
  return new Date(date).toLocaleDateString()
}

onMounted(() => {
  loadRequests()
})
</script>
