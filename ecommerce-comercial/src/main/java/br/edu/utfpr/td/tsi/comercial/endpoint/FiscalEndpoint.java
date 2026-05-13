package br.edu.utfpr.td.tsi.comercial.endpoint;

import br.edu.utfpr.td.tsi.comercial.model.PedidoRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fiscal")
@CrossOrigin(origins = "*")
public class FiscalEndpoint {

	@PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> emitirNotaFiscal(@RequestBody PedidoRequest pedido) {
		return ResponseEntity.status(HttpStatus.OK).body("NFE-00012345");
	}
}
