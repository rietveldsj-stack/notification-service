<script setup>
defineProps(['notifications'])
</script>

<template>
    <ul>
        <li v-for="notification in notifications" :key="notification.id">
            <span>TopicName: {{ notification.topicName }} createdAt: {{ new
                Date(notification.createdAt).toLocaleString() }}
                message: {{ notification.message }}</span>
        </li>
    </ul>
</template>