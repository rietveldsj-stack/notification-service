<script setup>
import { ref } from 'vue'
import NotificationFeed from './components/NotificationFeed.vue';
import LoginForm from './components/LoginForm.vue';
import TopicList from './components/TopicList.vue';

const token = ref(null)
const error = ref('')
let eventSource

const topics = ref([])

const notifications = ref([])

async function onLogin(credentials) {
  try {
    const res = await fetch('http://localhost:8083/api/auth/login', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(credentials)
    }
    )

    if (!res.ok) {
      const data = await res.json()
      error.value = data.message
      return
    }
    const data = await res.json()
    token.value = data.token
    error.value = ''
    loadTopics()

    eventSource = new EventSource(`http://localhost:8083/api/notifications/stream?token=${token.value}`)
    eventSource.onmessage = function (event) {
      notifications.value.unshift(JSON.parse(event.data))
    }

  } catch (e) {
    error.value = 'Server not reachable'
  }
}

function onLogout(){
  eventSource.close()
  token.value = null
  topics.value = []
  notifications.value = []
  error.value = ''
}

async function loadTopics() {

  try {
    const res = await fetch('http://localhost:8083/api/topics',
      { headers: { 'Authorization': `Bearer ${token.value}` } }
    )

    if (!res.ok) {
      error.value = "Could not load topics"
      return
    }

    const data = await res.json()
    topics.value = data

  } catch (e) {
    error.value = "Could not load topics"
  }

}


async function onSubscribe(topicId) {
  try {
    const res = await fetch(`http://localhost:8083/api/subscriptions/${topicId}`, {
      method: 'POST',
      headers: { 'Authorization': `Bearer ${token.value}` }
    })

    if (!res.ok) {
      const data = await res.json()
      error.value = data.message
      return
    }
    console.log(res)
    error.value = ''

  } catch (e) {
    error.value = "Could not subscribe"
  }
}

</script>

<template>
  <LoginForm v-if="token === null" @login="onLogin" :error="error"></LoginForm>
  <template v-else>
    <TopicList :topics="topics" @subscribe="onSubscribe"></TopicList>
    <p v-if="error">{{ error }}</p>
    <NotificationFeed :notifications="notifications"> </NotificationFeed>
    <button @click="onLogout">Logout</button>
  </template>


</template>