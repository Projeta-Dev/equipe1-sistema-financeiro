import Card from "../../components/Card/Card";
import { transactions } from "../../mockData";
import { calcularResumo, formatarMoeda } from "./Resumo";
import styles from "./Resumo.module.css";

export default function ResumoPage() {
  const { receitas, despesas, saldo } = calcularResumo(transactions);

  return (
    <main className={styles.pagina}>
      <h1 className={styles.titulo}>FinTrack</h1>
      <p className={styles.subtitulo}>Resumo do mês</p>

      <section className={styles.cards}>
        <Card title="Saldo">
          <p className={styles.valor}>{formatarMoeda(saldo)}</p>
        </Card>

        <Card title="Receitas">
          <p className={`${styles.valor} ${styles.receitas}`}>
            {formatarMoeda(receitas)}
          </p>
        </Card>

        <Card title="Despesas">
          <p className={`${styles.valor} ${styles.despesas}`}>
            {formatarMoeda(despesas)}
          </p>
        </Card>
      </section>
    </main>
  );
}