<script setup>

const props = defineProps(['laps'])
const emit = defineEmits(['remove'])

</script>

<template>
<ul>
    <li v-for="lap in laps" :key="lap.id">
      <span>Name: {{ lap.name }} with lap time: {{ lap.lapTime }}</span>
      <button @click="emit('remove', lap)">X</button>
    </li>
</ul>

</template>