<script setup>
import { ref } from 'vue'
import NotificationFeed from './components/NotificationFeed.vue';
import LoginForm from './components/LoginForm.vue';
import TopicList from './components/TopicList.vue';

const token = ref(null)
const error = ref('')

const topics = ref([])

const notifications = ref([
  { id: 1, message: 'test test', topicName: 'Tech', createdAt: '2026-10-29T19:30:00' },
  { id: 2, message: 'test boop', topicName: 'Movies', createdAt: '2026-10-29T19:30:00' },
  { id: 3, message: 'test blop', topicName: 'Sports', createdAt: '2026-10-29T19:30:00' }
])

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

  } catch (e) {
    error.value = 'Server not reachable'
  }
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
      headers: {'Authorization' : `Bearer ${token.value}`}
    })

    if(!res.ok){
      const data = await res.json()
      error.value = data.message
      return
    }
    console.log(res)
    error.value = ''

  } catch (e){
    error.value ="Could not subscribe"
  }
}

</script>

<template>
  <LoginForm v-if="token === null" @login="onLogin" :error="error"></LoginForm>
  <template v-else>
    <TopicList :topics="topics" @subscribe="onSubscribe"></TopicList>
    <p v-if="error">{{ error }}</p>
    <NotificationFeed :notifications="notifications"> </NotificationFeed>
  </template>


</template>