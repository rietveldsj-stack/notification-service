<script setup>
import { ref } from 'vue'

const emit = defineEmits(['lap'])

const name = ref('')
const lapTime = ref('')

function addLap(){
    emit('lap', {name: name.value, lapTime: lapTime.value})
    name.value=''
    lapTime.value=''
}

</script>

<template>
    <form @submit.prevent="addLap">
        <input v-model="name" required placeholder="Enter name"> <input type="number" v-model="lapTime" required placeholder="Enter laptime in seconds">
        <button>Add lap</button>
    </form>
</template>