<script setup>
import { ref } from 'vue'

const username = ref('')
const password = ref('')

const emit = defineEmits(['login'])

function login(){
    emit('login', {username: username.value, password: password.value})
    password.value=''
}
</script>

<template>
    <form @submit.prevent="login">
        <input v-model="username" required placeholder="Username"><input type="password" v-model="password" required placeholder="Password">
        <button>Login</button>
    </form>
</template>