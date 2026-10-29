<script setup>

defineProps(['topics'])
const emit = defineEmits(['subscribe'])

</script>

<template>
    <ul>
        <li v-for="topic in topics" :key="topic.id">
            <span>Name: {{ topic.name }}</span>
            <button @click="emit('subscribe', topic.id)">subscribe</button>
        </li>
    </ul>
</template>