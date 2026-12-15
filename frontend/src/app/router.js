import { useSyncExternalStore } from 'react'

const subscribe = (callback) => {
  window.addEventListener('popstate', callback)
  return () => window.removeEventListener('popstate', callback)
}

export const usePath = () =>
  useSyncExternalStore(subscribe, () => window.location.pathname)

export function navigate(to) {
  window.history.pushState(null, '', to)
  window.dispatchEvent(new PopStateEvent('popstate'))
}
