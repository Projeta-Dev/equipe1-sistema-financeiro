import styles from './Card.module.css'

// Use as="form" (ou "section", "article") para trocar o elemento HTML
export default function Card({ as: Element = 'div', title, className, children, ...props }) {
  return (
    <Element className={[styles.card, className].filter(Boolean).join(' ')} {...props}>
      {title && <h2 className={styles.title}>{title}</h2>}
      {children}
    </Element>
  )
}
