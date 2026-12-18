import HealthCheck from "../features/health/HealthCheck.jsx";
import LoginPage from "../features/login/LoginPage.jsx";

// Para criar uma tela nova, adicione uma linha aqui
export const routes = {
  "/": { label: "Início", Page: HealthCheck },
  "/login": { label: "Entrar", Page: LoginPage },
};