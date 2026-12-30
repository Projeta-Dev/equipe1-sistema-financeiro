import HealthCheck from "../features/health/HealthCheck.jsx";
import LoginPage from "../features/login/LoginPage.jsx";
import CadastroPage from "../features/cadastro/CadastroPage.jsx";
import ResumoPage from "../features/resumo/ResumoPage.jsx";

// Para criar uma tela nova, adicione uma linha aqui
export const routes = {
  "/health": { label: "Início", Page: HealthCheck },
  "/": { label: "Entrar", Page: LoginPage },
  "/cadastro": { label: "Criar conta", Page: CadastroPage },
  "/resumo": { label: "Resumo", Page: ResumoPage },
};
