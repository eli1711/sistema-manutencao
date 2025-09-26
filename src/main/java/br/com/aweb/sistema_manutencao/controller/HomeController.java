package br.com.aweb.sistema_manutencao.controller;

import br.com.aweb.sistema_manutencao.service.SolicitacaoManutencaoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final SolicitacaoManutencaoService service;

    public HomeController(SolicitacaoManutencaoService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index(Model model) {
        long abertas = service.contarAbertas();
        model.addAttribute("abertas", abertas);
        return "index";
    }
}
