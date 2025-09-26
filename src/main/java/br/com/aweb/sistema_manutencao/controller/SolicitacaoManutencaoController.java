package br.com.aweb.sistema_manutencao.controller;

import br.com.aweb.sistema_manutencao.model.SolicitacaoManutencao;
import br.com.aweb.sistema_manutencao.service.SolicitacaoManutencaoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/solicitacoes")
public class SolicitacaoManutencaoController {

    private final SolicitacaoManutencaoService service;

    public SolicitacaoManutencaoController(SolicitacaoManutencaoService service) {
        this.service = service;
    }
    @GetMapping("/home")
    public String home(Model model) {
    long abertas = service.contarAbertas();
        model.addAttribute("abertas", abertas);
    return "index";
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("solicitacoes", service.listarTodos());
        return "solicitacoes/listar";
    }

    @GetMapping("/nova")
    public String novaSolicitacao(Model model) {
        model.addAttribute("solicitacao", new SolicitacaoManutencao());
        return "solicitacoes/form";
    }

    @PostMapping
    public String salvar(@Valid @ModelAttribute("solicitacao") SolicitacaoManutencao solicitacao,
                         BindingResult result) {
        if (result.hasErrors()) {
            return "solicitacoes/form";
        }
        service.salvar(solicitacao);
        return "redirect:/solicitacoes";
    }

    @PostMapping("/{id}/finalizar")
    public String finalizar(@PathVariable Long id,
                            @RequestParam("acaoTomada") String acaoTomada) {
        service.finalizar(id, acaoTomada);
        return "redirect:/solicitacoes";
    }
}
