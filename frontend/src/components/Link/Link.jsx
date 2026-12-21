import { navigate } from '../../app/router.js'
import styles from './Link.module.css'

export default function Link({ to, className, onClick, ...props }) {
  function handleClick(event) {
    onClick?.(event)
    // Ctrl/Cmd+clique continua abrindo em nova aba
    if (event.defaultPrevented || event.button !== 0 || event.ctrlKey || event.metaKey || event.shiftKey)
      return
    event.preventDefault()
    navigate(to)
  }

  return (
    <a
      href={to}
      onClick={handleClick}
      className={[styles.link, className].filter(Boolean).join(' ')}
      {...props}
    />
  )
}
