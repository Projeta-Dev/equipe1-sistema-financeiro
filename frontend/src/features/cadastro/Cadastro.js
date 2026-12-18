export function validarCadastro(nome, email, senha, confirmarSenha) {
  const erros = {};

  if (!nome.trim()) {
    erros.nome = "Informe seu nome.";
  }

  if (!email.trim()) {
    erros.email = "Informe seu e-mail.";
  } else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
    erros.email = "Informe um e-mail válido.";
  }

  if (!senha) {
    erros.senha = "Informe sua senha.";
  } else if (senha.length < 8) {
    erros.senha = "A senha precisa ter pelo menos 8 caracteres.";
  } else if (!/[A-Z]/.test(senha)) {
    erros.senha = "A senha precisa ter uma letra maiúscula.";
  } else if (!/[0-9]/.test(senha)) {
    erros.senha = "A senha precisa ter um número.";
  } else if (!/[^A-Za-z0-9]/.test(senha)) {
    erros.senha = "A senha precisa ter um caractere especial.";
  }

  if (!confirmarSenha) {
    erros.confirmarSenha = "Confirme sua senha.";
  } else if (confirmarSenha !== senha) {
    erros.confirmarSenha = "As senhas não coincidem.";
  }

  return erros;
}