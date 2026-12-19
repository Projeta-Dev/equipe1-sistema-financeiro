import { useState } from "react";
import styles from "./Cadastro.module.css";
import { validarCadastro } from "./Cadastro.js";

export default function CadastroPage() {
  const [nome, setNome] = useState("");
  const [email, setEmail] = useState("");
  const [senha, setSenha] = useState("");
  const [confirmarSenha, setConfirmarSenha] = useState("");
  const [erros, setErros] = useState({});

  function handleSubmit(event) {
    event.preventDefault();
    const novosErros = validarCadastro(nome, email, senha, confirmarSenha);
    setErros(novosErros);
    if (Object.keys(novosErros).length === 0) {
      // TODO: ligar com a API de cadastro quando o back-end estiver pronto
    }
  }

  return (
    <main className={styles.page}>
      <h1 className={styles.title}>FinTrack</h1>
      <p className={styles.subtitle}>Crie sua conta</p>
      <form className={styles.card} onSubmit={handleSubmit} noValidate>
        <label className={styles.label} htmlFor="name">Nome</label>
        <input
          className={styles.input}
          id="name"
          type="text"
          placeholder="Seu nome"
          value={nome}
          onChange={(event) => setNome(event.target.value)}
        />
        {erros.nome && <p className={styles.error}>{erros.nome}</p>}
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
        <label className={styles.label} htmlFor="confirmPassword">Confirmar senha</label>
        <input
          className={styles.input}
          id="confirmPassword"
          type="password"
          placeholder="Repita sua senha"
          value={confirmarSenha}
          onChange={(event) => setConfirmarSenha(event.target.value)}
        />
        {erros.confirmarSenha && <p className={styles.error}>{erros.confirmarSenha}</p>}
        <button className={styles.button} type="submit">Criar conta</button>
        <p className={styles.footer}>
          Já tem conta? <a href="/login">Entrar</a>
        </p>
      </form>
    </main>
  );
}