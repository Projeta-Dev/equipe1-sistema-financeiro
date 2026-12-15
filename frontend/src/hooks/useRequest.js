import { useEffect, useState } from 'react'

const LOADING = { data: null, error: null, loading: true }

// Passe uma função estável (declarada fora do componente ou com useCallback).
export function useRequest(requestFn) {
  const [state, setState] = useState({ ...LOADING, source: requestFn, attempt: 0 })
  const [attempt, setAttempt] = useState(0)

  useEffect(() => {
    const controller = new AbortController()
    const done = (result) => {
      if (!controller.signal.aborted) {
        setState({ ...result, loading: false, source: requestFn, attempt })
      }
    }
    requestFn({ signal: controller.signal }).then(
      (data) => done({ data, error: null }),
      (error) => done({ data: null, error }),
    )
    return () => controller.abort()
  }, [requestFn, attempt])

  const current = state.source === requestFn && state.attempt === attempt
  const retry = () => setAttempt((n) => n + 1)

  return { ...(current ? state : LOADING), retry }
}
