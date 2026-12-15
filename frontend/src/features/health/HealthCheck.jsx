import Button from '../../components/Button/Button.jsx'
import { useRequest } from '../../hooks/useRequest.js'
import { getHello } from './healthService.js'
import styles from './HealthCheck.module.css'

export default function HealthCheck() {
  const { data, error, loading, retry } = useRequest(getHello)

  if (loading) return <p>Carregando...</p>

  if (error) {
    return (
      <div role="alert">
        <p className={styles.error}>{error.message}</p>
        <Button onClick={retry}>Tentar de novo</Button>
      </div>
    )
  }

  return <p className={styles.success}>Back-end respondeu: {String(data?.message ?? data)}</p>
}
