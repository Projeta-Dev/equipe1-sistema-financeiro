package com.fintrack.shared;

/*
 * FT-501 e FT-503 | Rotina que roda sozinha todo dia.
 *
 * O que fazer:
 * 1. Coloque @Component e receba RecurrenceService e BillService pelo construtor.
 * 2. Crie um método com @Scheduled(cron = "${fintrack.jobs.daily-cron}", zone = "${fintrack.jobs.zone}").
 * 3. Dentro dele: recurrenceService.generateDueTransactions(hoje) e billService.generateDueReminders(hoje),
 *    cada um no seu try/catch, para um erro não impedir o outro.
 * 4. Acrescente @EnableScheduling na FinTrackApplication.
 *
 * Dica: hoje = LocalDate.now(ZoneId.of("America/Sao_Paulo")).
 */
public class DailyScheduler {
}
