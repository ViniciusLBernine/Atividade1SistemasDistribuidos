package br.edu.utfpr.td.tsi.comercial.endpoint;

import br.edu.utfpr.td.tsi.comercial.model.Produto;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/ecommerce.produtos")
@CrossOrigin(origins = "*")
public class ProdutoEndpoint {

	@GetMapping(value = "/catalogo", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> carregarCatalogo() {
		return ResponseEntity.status(HttpStatus.OK).body(criarProdutos());
	}

	@PostMapping(value = "/baixa", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> baixarEstoque(@RequestBody List<String> produtosIds) {
		return ResponseEntity.status(HttpStatus.OK).body("Estoque atualizado com sucesso para os IDs: " + produtosIds);
	}

	private List<Produto> criarProdutos() {
		List<Produto> produtos = new ArrayList<>();
		produtos.add(new Produto().id("1").nome("Notebook Alto Desempenho").urlImagem(
				"https://cdn.awsli.com.br/600x450/2179/2179851/produto/346101469/notebook-dell-vostro-3401--8--6bdzezwqu6.png")
				.preco(new BigDecimal("4500.00")).quantidadeEmEstoque(10));
		produtos.add(new Produto().id("2").nome("Smartphone Avancado").urlImagem(
				"https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/Samsung_Galaxy_S24_%28cropped%29.jpg/250px-Samsung_Galaxy_S24_%28cropped%29.jpg")
				.preco(new BigDecimal("2500.00")).quantidadeEmEstoque(15));
		return produtos;
	}
}
