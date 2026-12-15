// Recebe 'AAAA-MM-DD'. Sem usar new Date, que mudaria o dia por causa do fuso.
export function formatDate(isoDate) {
  const [year, month, day] = isoDate.split('-')
  return `${day}/${month}/${year}`
}
