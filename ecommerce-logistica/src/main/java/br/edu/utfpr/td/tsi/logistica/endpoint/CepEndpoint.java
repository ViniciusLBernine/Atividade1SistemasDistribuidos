package br.edu.utfpr.td.tsi.logistica.endpoint;

import br.edu.utfpr.td.tsi.logistica.model.Endereco;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cep")
@CrossOrigin(origins = "*")
public class CepEndpoint {

	@GetMapping(value = "/{cep}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> consultarCep(@PathVariable String cep) {
		Endereco endereco = new Endereco().cep(cep).logradouro("Rua Universitaria").bairro("Jardim Santa Maria")
				.cidade("Toledo").uf("PR");
		return ResponseEntity.status(HttpStatus.OK).body(endereco);
	}
}
