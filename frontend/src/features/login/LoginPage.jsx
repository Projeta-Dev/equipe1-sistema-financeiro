import { useState } from "react";
import { AuthLayout, Button, Card, Link, TextField } from "../../components/index.js";
import { validarLogin } from "./Login.js";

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
    <AuthLayout title="FinTrack" subtitle="Controle suas finanças">
      <Card as="form" onSubmit={handleSubmit} noValidate>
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
          autoComplete="current-password"
          placeholder="Sua senha"
          value={senha}
          onChange={(event) => setSenha(event.target.value)}
          error={erros.senha}
        />
        <Button type="submit" fullWidth>
          Entrar
        </Button>
        <p>
          Ainda não tem conta? <Link to="/cadastro">Criar conta</Link>
        </p>
      </Card>
    </AuthLayout>
  );
}
