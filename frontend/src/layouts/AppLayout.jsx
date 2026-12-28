import Link from "../components/Link/Link.jsx";
import { routes } from "../app/routes.js";
import styles from "./AppLayout.module.css";
import { Button } from "../components/index.js";

const navItems = Object.entries(routes).filter(
  ([path]) => path !== "/" && path !== "/cadastro",
);

export default function AppLayout({ children, currentPath }) {
  const currentLabel =
    currentPath === "/" ? "Painel" : (routes[currentPath]?.label ?? "Página");

  return (
    <div className={styles.layout}>
      <aside className={styles.sidebar}>
        <Link to="/resumo" className={styles.brand}>
          <span className={styles.brandMark} aria-hidden="true">
            F
          </span>
          <span>
            <strong>FinTrack</strong>
            <small>Controle financeiro</small>
          </span>
        </Link>

        <nav className={styles.navigation} aria-label="Navegação principal">
          <p className={styles.sectionTitle}>FINANÇAS</p>
          {navItems.map(([path, route]) => {
            const label = path === "/" ? "Painel" : route.label;

            return (
              <Link
                key={path}
                to={path}
                className={`${styles.navLink} ${currentPath === path ? styles.active : ""}`}
                aria-current={currentPath === path ? "page" : undefined}
              >
                <svg
                  className={styles.navIcon}
                  viewBox="0 0 20 20"
                  fill="none"
                  aria-hidden="true"
                >
                  <rect x="2.5" y="2.5" width="6" height="6" rx="1.5" />
                  <rect x="11.5" y="2.5" width="6" height="6" rx="1.5" />
                  <rect x="2.5" y="11.5" width="6" height="6" rx="1.5" />
                  <rect x="11.5" y="11.5" width="6" height="6" rx="1.5" />
                </svg>
                {label}
              </Link>
            );
          })}
        </nav>

        <div className={styles.account}>
          <p className={styles.sectionTitle}>CONTA</p>
          <p className={styles.accountDescription}>
            Acesse sua conta para continuar.
          </p>

          <Link to="/">
            <Button type="submit" fullWidth>
              Entrar na conta
            </Button>
          </Link>
        </div>
      </aside>

      <main className={styles.main}>
        <div className={styles.content}>{children}</div>
      </main>
    </div>
  );
}
