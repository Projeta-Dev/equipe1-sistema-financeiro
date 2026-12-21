import { useState } from "react";
import { AuthLayout, Button, Card, Link, TextField } from "../../components/index.js";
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
    <AuthLayout title="FinTrack" subtitle="Crie sua conta">
      <Card as="form" onSubmit={handleSubmit} noValidate>
        <TextField
          id="name"
          label="Nome"
          type="text"
          autoComplete="name"
          placeholder="Seu nome"
          value={nome}
          onChange={(event) => setNome(event.target.value)}
          error={erros.nome}
        />
        <TextField
          id="email"
          label="E-mail"
          type="email"
          autoComplete="email"
          placeholder="seu@email.com"
          value={email}
          onChange={(event) => setEmail(event.target.value)}
          error={erros.email}
        />
        <TextField
          id="password"
          label="Senha"
          type="password"
          autoComplete="new-password"
          placeholder="Sua senha"
          value={senha}
          onChange={(event) => setSenha(event.target.value)}
          error={erros.senha}
        />
        <TextField
          id="confirmPassword"
          label="Confirmar senha"
          type="password"
          autoComplete="new-password"
          placeholder="Repita sua senha"
          value={confirmarSenha}
          onChange={(event) => setConfirmarSenha(event.target.value)}
          error={erros.confirmarSenha}
        />
        <Button type="submit" fullWidth>
          Criar conta
        </Button>
        <p>
          Já tem conta? <Link to="/login">Entrar</Link>
        </p>
      </Card>
    </AuthLayout>
  );
}
