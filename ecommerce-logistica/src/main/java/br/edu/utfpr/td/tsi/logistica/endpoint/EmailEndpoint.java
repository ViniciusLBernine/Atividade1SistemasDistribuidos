package br.edu.utfpr.td.tsi.logistica.endpoint;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@CrossOrigin(origins = "*")
public class EmailEndpoint {

	@PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> enviarEmail(@RequestBody String payload) {
		System.out.println("[SERVICO DE EMAIL] Disparando notificação: " + payload);
		return ResponseEntity.status(HttpStatus.OK).body("Notificação enviada com sucesso.");
	}
}
