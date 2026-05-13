package br.edu.utfpr.td.tsi.logistica.endpoint;

import br.edu.utfpr.td.tsi.logistica.model.PedidoRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/entrega")
@CrossOrigin(origins = "*")
public class EntregaEndpoint {

	@PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> agendarEntrega(@RequestBody PedidoRequest pedido) {
		return ResponseEntity.status(HttpStatus.OK).body("ENTREGA-1234");
	}
}
