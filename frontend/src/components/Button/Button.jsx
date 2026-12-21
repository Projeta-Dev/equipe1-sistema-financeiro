import styles from './Button.module.css'

// variant: 'primary' (btn-primary) | 'secondary' | 'outline-primary'
export default function Button({
  variant = 'primary',
  type = 'button',
  fullWidth = false,
  className,
  ...props
}) {
  const classes = [styles.button, styles[variant], fullWidth && styles.fullWidth, className]
    .filter(Boolean)
    .join(' ')

  return <button type={type} className={classes} {...props} />
}
