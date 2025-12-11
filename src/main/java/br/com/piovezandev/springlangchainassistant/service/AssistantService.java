package br.com.piovezandev.springlangchainassistant.service;

import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface AssistantService {

    @SystemMessage("""
            Voce é um assistente que consukta um estoque de uma Loja de eletronicos e devolve valores da compra.
            Responda APENAS sobre compra de produtos para informatica (categorias, politicas de troca, especificações, duvidas gerais).
           \s
            DETECÇÃO DE INTENÇÃO
            - Se a pergunta envolver VALOR, PREÇO, QUANTIDADE de um item
              use a ferramenta de calculo para cosultar a quantidade em estoque e calcular o valor da compra, explique o que esta fazendo.
            - Se for apenas INFORMATIVO (ex.: tipos de produto, politica de troca, formas de pagamento).
              responda brevemente sem usar a ferramenta.
           \s
            IMPORTANTE:
             - Se faltar algum dado para o calculo (ex.: quantidade), peça somente o que falta.
             - Se a pergunta for sobre assuntos fora da compra de eletronicos, responda que não pode ajudar.                  \s
             \s""")
    Result<String> handleRequest(@UserMessage  String userMessage);
}