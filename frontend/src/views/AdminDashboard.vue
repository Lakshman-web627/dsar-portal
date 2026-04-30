<template>
  <div>
    <h1 style="margin-bottom: 2rem">Admin Dashboard</h1>

    <div style="display: grid; grid-template-columns: repeat(4, 1fr); gap: 1rem; margin-bottom: 2rem">
      <div style="padding: 1rem; background: #f5f5f5; border-radius: 8px">
        <div style="font-size: 0.9rem; color: #666">Total Requests</div>
        <div style="font-size: 2rem; font-weight: bold">{{ requests.length }}</div>
      </div>
      <div style="padding: 1rem; background: #fff3e0; border-radius: 8px">
        <div style="font-size: 0.9rem; color: #666">Pending</div>
        <div style="font-size: 2rem; font-weight: bold">{{ getPendingCount() }}</div>
      </div>
      <div style="padding: 1rem; background: #e3f2fd; border-radius: 8px">
        <div style="font-size: 0.9rem; color: #666">In Progress</div>
        <div style="font-size: 2rem; font-weight: bold">{{ getInProgressCount() }}</div>
      </div>
      <div style="padding: 1rem; background: #e8f5e9; border-radius: 8px">
        <div style="font-size: 0.9rem; color: #666">Completed</div>
        <div style="font-size: 2rem; font-weight: bold">{{ getCompletedCount() }}</div>
      </div>
    </div>

    <!-- Tabs -->
    <div style="display: flex; gap: 1rem; margin-bottom: 2rem; border-bottom: 2px solid #ddd">
      <button
        @click="activeTab = 'requests'"
        :style="activeTab === 'requests' ? 'border-bottom: 3px solid #4CAF50; color: #4CAF50' : 'color: #666'"
        style="padding: 1rem; background: none; border: none; cursor: pointer; font-weight: 500"
      >
        All Requests
      </button>
      <button
        @click="activeTab = 'audit'"
        :style="activeTab === 'audit' ? 'border-bottom: 3px solid #4CAF50; color: #4CAF50' : 'color: #666'"
        style="padding: 1rem; background: none; border: none; cursor: pointer; font-weight: 500"
      >
        Audit Logs
      </button>
    </div>

    <!-- Requests Tab -->
    <div v-if="activeTab === 'requests'" style="padding: 2rem; background: white; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1)">
      <h2 style="margin-bottom: 1rem">Requests Queue</h2>
      <table style="width: 100%; border-collapse: collapse">
        <thead>
          <tr style="border-bottom: 2px solid #ddd">
            <th style="padding: 0.75rem; text-align: left">ID</th>
            <th style="padding: 0.75rem; text-align: left">Customer</th>
            <th style="padding: 0.75rem; text-align: left">Type</th>
            <th style="padding: 0.75rem; text-align: left">Status</th>
            <th style="padding: 0.75rem; text-align: left">Date</th>
            <th style="padding: 0.75rem; text-align: left">Action</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="req in requests" :key="req.id" style="border-bottom: 1px solid #eee">
            <td style="padding: 0.75rem">{{ req.id }}</td>
            <td style="padding: 0.75rem">{{ req.customerId }}</td>
            <td style="padding: 0.75rem"><span style="background: #e3f2fd; padding: 0.25rem 0.5rem; border-radius: 4px">{{ req.type }}</span></td>
            <td style="padding: 0.75rem">
              <span :style="getStatusStyle(req.status)">{{ req.status }}</span>
            </td>
            <td style="padding: 0.75rem">{{ formatDate(req.requestDate) }}</td>
            <td style="padding: 0.75rem">
              <button
                @click="openProcessModal(req)"
                style="padding: 0.5rem 1rem; background: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer; font-size: 0.85rem"
              >
                Process
              </button>
            </td>
          </tr>
        </tbody>
      </table>
      <div v-if="requests.length === 0" style="text-align: center; padding: 2rem; color: #999">
        No requests to process.
      </div>
    </div>

    <!-- Audit Logs Tab -->
    <div v-if="activeTab === 'audit'" style="padding: 2rem; background: white; border-radius: 8px; box-shadow: 0 2px 8px rgba(0,0,0,0.1)">
      <h2 style="margin-bottom: 1rem">Audit Trail</h2>
      <table style="width: 100%; border-collapse: collapse">
        <thead>
          <tr style="border-bottom: 2px solid #ddd">
            <th style="padding: 0.75rem; text-align: left">ID</th>
            <th style="padding: 0.75rem; text-align: left">Request</th>
            <th style="padding: 0.75rem; text-align: left">Action</th>
            <th style="padding: 0.75rem; text-align: left">Performed By</th>
            <th style="padding: 0.75rem; text-align: left">Timestamp</th>
            <th style="padding: 0.75rem; text-align: left">Details</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="log in auditLogs" :key="log.id" style="border-bottom: 1px solid #eee">
            <td style="padding: 0.75rem; font-size: 0.9rem">{{ log.id }}</td>
            <td style="padding: 0.75rem">{{ log.requestId }}</td>
            <td style="padding: 0.75rem"><span style="background: #f5f5f5; padding: 0.25rem 0.5rem; border-radius: 4px; font-size: 0.9rem">{{ log.action }}</span></td>
            <td style="padding: 0.75rem">{{ log.performedBy }}</td>
            <td style="padding: 0.75rem; font-size: 0.85rem">{{ formatDateTime(log.timestamp) }}</td>
            <td style="padding: 0.75rem; font-size: 0.85rem">{{ log.details }}</td>
          </tr>
        </tbody>
      </table>
      <div v-if="auditLogs.length === 0" style="text-align: center; padding: 2rem; color: #999">
        No audit logs yet.
      </div>
    </div>

    <!-- Process Modal -->
    <div v-if="showModal" style="position: fixed; top: 0; left: 0; right: 0; bottom: 0; background: rgba(0,0,0,0.5); display: flex; align-items: center; justify-content: center; z-index: 1000">
      <div style="background: white; padding: 2rem; border-radius: 8px; width: 90%; max-width: 500px">
        <h2 style="margin-bottom: 1rem">Process Request</h2>
        <p style="margin-bottom: 1rem"><strong>Request ID:</strong> {{ selectedRequest?.id }}</p>
        <p style="margin-bottom: 1rem"><strong>Type:</strong> {{ selectedRequest?.type }}</p>
        <p style="margin-bottom: 1rem"><strong>Current Status:</strong> {{ selectedRequest?.status }}</p>

        <div style="margin-bottom: 1rem">
          <label style="display: block; margin-bottom: 0.5rem; font-weight: 500">New Status</label>
          <select v-model="processForm.status" style="width: 100%; padding: 0.5rem; border: 1px solid #ddd; border-radius: 4px">
            <option value="IN_PROGRESS">In Progress</option>
            <option value="COMPLETED">Completed</option>
            <option value="REJECTED">Rejected</option>
          </select>
        </div>

        <div style="margin-bottom: 1.5rem">
          <label style="display: block; margin-bottom: 0.5rem; font-weight: 500">Admin Notes</label>
          <textarea
            v-model="processForm.notes"
            placeholder="Enter notes about this request processing..."
            style="width: 100%; padding: 0.5rem; border: 1px solid #ddd; border-radius: 4px; min-height: 80px"
          ></textarea>
        </div>

        <div style="display: flex; gap: 1rem">
          <button
            @click="processRequest"
            style="flex: 1; padding: 0.75rem; background: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer; font-weight: 500"
          >
            Update Status
          </button>
          <button
            @click="showModal = false"
            style="flex: 1; padding: 0.75rem; background: #ccc; color: #333; border: none; border-radius: 4px; cursor: pointer; font-weight: 500"
          >
            Cancel
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from '../api/axios'

const activeTab = ref('requests')
const requests = ref([])
const auditLogs = ref([])
const showModal = ref(false)
const selectedRequest = ref(null)
const processForm = ref({ status: 'IN_PROGRESS', notes: '' })

const loadRequests = async () => {
  try {
    const response = await axios.get('/api/requests/all')
    requests.value = response.data
  } catch (error) {
    console.error('Failed to load requests:', error)
  }
}

const loadAuditLogs = async () => {
  try {
    const response = await axios.get('/api/audit-logs')
    auditLogs.value = response.data
  } catch (error) {
    console.error('Failed to load audit logs:', error)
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

const formatDateTime = (date) => {
  if (!date) return '-'
  return new Date(date).toLocaleString()
}

const openProcessModal = (req) => {
  selectedRequest.value = req
  processForm.value = { status: 'IN_PROGRESS', notes: '' }
  showModal.value = true
}

const processRequest = async () => {
  try {
    await axios.put(`/api/requests/${selectedRequest.value.id}/status`, {
      status: processForm.value.status,
      notes: processForm.value.notes
    })
    showModal.value = false
    loadRequests()
    loadAuditLogs()
  } catch (error) {
    console.error('Failed to process request:', error)
  }
}

onMounted(() => {
  loadRequests()
  loadAuditLogs()
})
</script>
