import styles from "./Login.module.css";

export default function LoginPage() {
  return (
    <main className={styles.page}>
      <h1 className={styles.title}>FinTrack</h1>
      <p className={styles.subtitle}>Controle suas finanças</p>

      <form className={styles.card}>
        <label className={styles.label} htmlFor="email">
          E-mail
        </label>
        <input
          className={styles.input}
          id="email"
          type="email"
          placeholder="seu@email.com"
        />

        <label className={styles.label} htmlFor="password">
          Senha
        </label>
        <input
          className={styles.input}
          id="password"
          type="password"
          placeholder="Sua senha"
        />

        <button className={styles.button} type="submit">
          Entrar
        </button>

        <p className={styles.footer}>
          Ainda não tem conta? <a href="/cadastro">Criar conta</a>
        </p>
      </form>
    </main>
  );
}