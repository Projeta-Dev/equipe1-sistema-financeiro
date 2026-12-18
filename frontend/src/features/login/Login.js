export function validarLogin(email, senha) {
  const erros = {};

  if (!email.trim()) {
    erros.email = "Informe seu e-mail.";
  } else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
    erros.email = "Informe um e-mail válido.";
  }

  if (!senha) {
    erros.senha = "Informe sua senha.";
  }

  return erros;
}