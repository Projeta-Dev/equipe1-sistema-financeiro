import styles from './AuthLayout.module.css'

// Estrutura comum das telas de login e cadastro
export default function AuthLayout({ title, subtitle, children }) {
  return (
    <main className={styles.page}>
      <h1 className={styles.title}>{title}</h1>
      <p className={styles.subtitle}>{subtitle}</p>
      <div className={styles.content}>{children}</div>
    </main>
  )
}
