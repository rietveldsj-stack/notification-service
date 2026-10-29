<script setup>
import { ref, computed } from 'vue'
import LapForm from './LapForm.vue'
import LapList from './LapList.vue'

let id = 0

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

function removeLap(lap){
  laps.value = laps.value.filter((l) => l !== lap)
}

function onLap(lap){
  laps.value.push({
    id: id++, name: lap.name, lapTime: lap.lapTime
  })
}

</script>

<template>
  <LapForm  @lap="onLap"/>
  <span v-if="laps.length === 0">No laps yet</span>
  <LapList v-else :laps="sortedLaps" @remove="removeLap"/>
  <br>
  <button @click="sorted = !sorted">
    {{ sorted ? 'Go back' : 'Sort the list on fastest time' }}
  </button>
</template>

<style>
</style>