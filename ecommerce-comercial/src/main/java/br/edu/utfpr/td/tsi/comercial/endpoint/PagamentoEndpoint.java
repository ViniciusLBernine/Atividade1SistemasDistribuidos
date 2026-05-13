package br.edu.utfpr.td.tsi.comercial.endpoint;

import br.edu.utfpr.td.tsi.comercial.model.PagamentoRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pagamento")
@CrossOrigin(origins = "*")
public class PagamentoEndpoint {

	@PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> autorizarPagamento(@RequestBody PagamentoRequest request) {
		return ResponseEntity.status(HttpStatus.OK).body(true);
	}
}
