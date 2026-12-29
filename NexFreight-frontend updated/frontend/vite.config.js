import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'
const api = 'http://localhost:8081'
export default defineConfig({ plugins: [react()], server: { port: 5173, strictPort: true, proxy: { '/api': api, '/auth': api } } })
