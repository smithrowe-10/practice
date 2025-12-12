import { createRoot } from 'react-dom/client'
import Axios from './practice/Axios'

const app = {
  axios: <Axios />
}

createRoot(document.getElementById('root')).render(app.axios)
