import Link from '../components/Link/Link.jsx'
import { usePath } from './router.js'
import { routes } from './routes.js'

export default function App() {
  const path = usePath()
  const Page = routes[path]?.Page

  return (
    <main>
      <h1>FinTrack</h1>
      <nav>
        {Object.entries(routes).map(([to, { label }]) => (
          <Link key={to} to={to} aria-current={to === path ? 'page' : undefined}>
            {label}
          </Link>
        ))}
      </nav>
      {Page ? <Page /> : <p>Página não encontrada.</p>}
    </main>
  )
}
