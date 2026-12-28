import { usePath } from "./router.js";
import { routes } from "./routes.js";
import AppLayout from "../layouts/AppLayout.jsx";

export default function App() {
  const path = usePath();
  const Page = routes[path]?.Page;

  if (!Page)
    return (
      <main>
        <p>Página não encontrada.</p>
      </main>
    );
  if (path === "/" || path === "/cadastro") return <Page />;

  return (
    <AppLayout currentPath={path}>
      <Page />
    </AppLayout>
  );
}
