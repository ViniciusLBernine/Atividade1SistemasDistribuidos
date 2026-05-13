package br.edu.utfpr.td.tsi.loja.service;

import br.edu.utfpr.td.tsi.loja.model.PagamentoRequest;
import br.edu.utfpr.td.tsi.loja.model.PedidoRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Service
public class OrquestradorLojaService {

	private final RestTemplate restTemplate = new RestTemplate();

	// Projeto ecommerce-comercial: Produtos, Pagamento, Fiscal
	private static final String URL_COMERCIAL = "http://localhost:8081";

	// Projeto ecommerce-logistica: CEP, Entrega, Email
	private static final String URL_LOGISTICA = "http://localhost:8082";

	public String processarCompra(PedidoRequest pedido) {

		System.out.println("--- INICIANDO ORQUESTRAÇÃO DE COMPRA ---");

		BigDecimal valorTotal = pedido.getValorBase() != null ? pedido.getValorBase() : BigDecimal.ZERO;

		if (pedido.getPagamento() == null) {
			pedido.setPagamento(new PagamentoRequest());
		}
		pedido.getPagamento().valorTotal(valorTotal);

		// Passo 4: Consultar CEP para preenchimento do endereço
		String enderecoJson = restTemplate.getForObject(URL_LOGISTICA + "/api/cep/" + pedido.getCep(), String.class);
		System.out.println("Endereço consultado via CEP: " + enderecoJson);

		// Passo 6: E-mail de confirmação da compra
		notificarEmail("Confirmação de pedido iniciada para: " + pedido.getEmailUsuario());

		// Passo 7: Transação de pagamento
		ResponseEntity<Boolean> resPagamento = restTemplate.postForEntity(URL_COMERCIAL + "/api/pagamento",
				pedido.getPagamento(), Boolean.class);

		// Passo 8: E-mail com resultado do pagamento
		if (Boolean.TRUE.equals(resPagamento.getBody())) {
			notificarEmail("Pagamento aprovado com sucesso no valor de R$ " + valorTotal.toPlainString());
		} else {
			notificarEmail("Pagamento recusado.");
			throw new RuntimeException("Falha na transação de pagamento.");
		}

		// Passo 9: Nota fiscal + baixa de estoque
		ResponseEntity<String> resFiscal = restTemplate.postForEntity(URL_COMERCIAL + "/api/fiscal", pedido,
				String.class);
		String chaveNfe = resFiscal.getBody();

		restTemplate.postForEntity(URL_COMERCIAL + "/ecommerce.produtos/baixa", pedido.getProdutosIds(), String.class);

		// Passo 10: E-mail com nota fiscal
		notificarEmail("Nota Fiscal emitida com a chave: " + chaveNfe);

		// Passo 11: Disponibilizar para entrega
		ResponseEntity<String> resEntrega = restTemplate.postForEntity(URL_LOGISTICA + "/api/entrega", pedido,
				String.class);
		String codigoEntrega = resEntrega.getBody();

		// Passo 12: E-mail com dados da entrega
		notificarEmail("Pedido encaminhado para entrega. Código de envio: " + codigoEntrega);

		System.out.println("--- ORQUESTRAÇÃO FINALIZADA COM SUCESSO ---");
		return "Pedido Aprovado! NFe: " + chaveNfe + " | Entrega: " + codigoEntrega + " | Total Pago: R$ "
				+ valorTotal.toPlainString();
	}

	private void notificarEmail(String mensagem) {
		try {
			restTemplate.postForEntity(URL_LOGISTICA + "/api/email", mensagem, String.class);
		} catch (Exception e) {
			System.err.println("Aviso ao notificar serviço de e-mail: " + e.getMessage());
		}
	}
}
