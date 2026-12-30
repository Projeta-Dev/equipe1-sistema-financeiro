import Link from '../Link/Link.jsx'
import styles from './Button.module.css'

// variant: 'primary' (btn-primary) | 'secondary' | 'outline-primary'
// to: se informado, renderiza como link de navegação com visual de botão
export default function Button({
  variant = 'primary',
  type = 'button',
  fullWidth = false,
  to,
  className,
  ...props
}) {
  const classes = [styles.button, styles[variant], fullWidth && styles.fullWidth, className]
    .filter(Boolean)
    .join(' ')

  if (to) {
    return <Link to={to} className={classes} {...props} />
  }

  return <button type={type} className={classes} {...props} />
}