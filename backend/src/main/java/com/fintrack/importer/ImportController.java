package com.fintrack.importer;

/*
 * FT-304 | Rota POST /transactions/import.
 *
 * O que fazer:
 * 1. Coloque @RestController e @RequestMapping("/transactions/import").
 * 2. @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE) recebendo @RequestParam("file") MultipartFile
 *    file, @RequestParam Long accountId e @AuthenticationPrincipal Jwt jwt.
 *
 * Dica: O controller não tem regra nenhuma. Se aparecer um if aqui, ele provavelmente pertence ao service.
 */
public class ImportController {
}
