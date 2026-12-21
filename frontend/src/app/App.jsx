import { usePath } from './router.js'
import { routes } from './routes.js'

export default function App() {
  const path = usePath()
  const Page = routes[path]?.Page

  return Page ? <Page /> : <main><p>Página não encontrada.</p></main>
}
