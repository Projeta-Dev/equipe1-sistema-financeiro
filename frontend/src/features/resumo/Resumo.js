export function calcularResumo(transactions, referencia = new Date()) {
  const mesAtual = transactions.filter((transacao) => {
    const data = new Date(transacao.transaction_date);
    return (
      data.getFullYear() === referencia.getFullYear() &&
      data.getMonth() === referencia.getMonth()
    );
  });

  const receitas = mesAtual
    .filter((transacao) => transacao.type === "INCOME")
    .reduce((total, transacao) => total + transacao.amount, 0);

  const despesas = mesAtual
    .filter((transacao) => transacao.type === "EXPENSE")
    .reduce((total, transacao) => total + transacao.amount, 0);

  return {
    receitas,
    despesas,
    saldo: receitas - despesas,
  };
}

export function formatarMoeda(valor) {
  return valor.toLocaleString("pt-BR", {
    style: "currency",
    currency: "BRL",
  });
}