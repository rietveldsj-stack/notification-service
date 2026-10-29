<script setup>
import { ref } from 'vue'
import NotificationFeed from './components/NotificationFeed.vue';
import LoginForm from './components/LoginForm.vue';
import TopicList from './components/TopicList.vue';

const token = ref(null)

const topics = ref([
  {id: 1, name: 'Tech'},
  {id: 2, name: 'Movies'},
  {id: 3, name: 'Sports'}])

const notifications = ref([
  {id: 1, message: 'test test', topicName: 'Tech', createdAt: '2026-10-29T19:30:00'},
  {id: 2, message: 'test boop', topicName: 'Movies', createdAt: '2026-10-29T19:30:00'},
  {id: 3, message: 'test blop', topicName: 'Sports', createdAt: '2026-10-29T19:30:00'}
])

function onLogin(credentials){
  console.log(credentials)
  token.value = "12321839213"
}

function onSubscribe(topicId){
  console.log(topicId)
}
</script>

<template>
  <LoginForm v-if="token === null" @login="onLogin"></LoginForm>
  <template v-else>
    <TopicList :topics="topics" @subscribe="onSubscribe"></TopicList>
    <NotificationFeed :notifications="notifications"> </NotificationFeed>
  </template>
  
  
</template>