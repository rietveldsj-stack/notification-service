<script setup>
import { ref, computed } from 'vue'

let id = 0

const name = ref('')
const lapTime = ref('')
const laps = ref([])
const sorted = ref(false)

const sortedLaps = computed(() => {
  if (sorted.value === false){
    return laps.value
  } 
  else {
    const lapsCopy = [...laps.value]
    return lapsCopy.sort((a, b) => a.lapTime - b.lapTime)
  }
})

function addLap(){
laps.value.push({id: id++, name: name.value, lapTime: lapTime.value})
name.value =''
lapTime.value=''
}

function removeLap(lap){
  laps.value = laps.value.filter((l) => l !== lap)
}

</script>

<template>
  <form @submit.prevent="addLap">
    <input v-model="name" required placeholder="Name"> <input type="number" v-model="lapTime" required placeholder="Time">
    <button>Add lap!</button>
  </form>
  <span v-if="laps.length === 0">No laps yet</span>
  <ul v-else>
    <li v-for="lap in sortedLaps" :key="lap.id">
      <span>Name: {{ lap.name }} with lap time: {{ lap.lapTime }}s</span>
      <button @click="removeLap(lap)">X</button>
    </li>
  </ul>
  <br>
  <button @click="sorted = !sorted">
    {{ sorted ? 'Go back' : 'Sort the list on fastest time' }}
  </button>
</template>

<style>
</style>