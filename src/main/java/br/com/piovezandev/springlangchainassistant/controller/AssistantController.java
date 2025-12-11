package br.com.piovezandev.springlangchainassistant.controller;


import br.com.piovezandev.springlangchainassistant.service.AssistantService;
import dev.langchain4j.service.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AssistantController {

    @Autowired
    private AssistantService assistant;

    @PostMapping("/assistant")
    public String assistant(@RequestBody String message) {
        Result<String> result = assistant.handleRequest(message);
        return result.content();
    }

}