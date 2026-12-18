import { useState } from "react";
import styles from "./Login.module.css";
import { validarLogin } from "./validacaoLogin.js";

export default function LoginPage() {
  const [email, setEmail] = useState("");
  const [senha, setSenha] = useState("");
  const [erros, setErros] = useState({});

  function handleSubmit(event) {
    event.preventDefault();
    const novosErros = validarLogin(email, senha);
    setErros(novosErros);
    if (Object.keys(novosErros).length === 0) {
      // TODO: ligar com a API de login quando o back-end estiver pronto
    }
  }

  return (
    <main className={styles.page}>
      <h1 className={styles.title}>FinTrack</h1>
      <p className={styles.subtitle}>Controle suas finanças</p>
      <form className={styles.card} onSubmit={handleSubmit} noValidate>
        <label className={styles.label} htmlFor="email">E-mail</label>
        <input
          className={styles.input}
          id="email"
          type="email"
          placeholder="seu@email.com"
          value={email}
          onChange={(event) => setEmail(event.target.value)}
        />
        {erros.email && <p className={styles.error}>{erros.email}</p>}
        <label className={styles.label} htmlFor="password">Senha</label>
        <input
          className={styles.input}
          id="password"
          type="password"
          placeholder="Sua senha"
          value={senha}
          onChange={(event) => setSenha(event.target.value)}
        />
        {erros.senha && <p className={styles.error}>{erros.senha}</p>}
        <button className={styles.button} type="submit">Entrar</button>
        <p className={styles.footer}>
          Ainda não tem conta? <a href="/cadastro">Criar conta</a>
        </p>
      </form>
    </main>
  );
}