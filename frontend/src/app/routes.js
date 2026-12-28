import HealthCheck from "../features/health/HealthCheck.jsx";
import LoginPage from "../features/login/LoginPage.jsx";
import CadastroPage from "../features/cadastro/CadastroPage.jsx";

// Para criar uma tela nova, adicione uma linha aqui
export const routes = {
  "/health": { label: "Início", Page: HealthCheck },
  "/": { label: "Entrar", Page: LoginPage },
  "/cadastro": { label: "Criar conta", Page: CadastroPage },
};
