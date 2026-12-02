package com.valoinfo.controller;

import com.valoinfo.model.ContaRiot;
import com.valoinfo.repository.PersonagemRepository;
import com.valoinfo.service.ContaRiotService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {

    private static final String SESSAO_USUARIO = "usuarioLogado";

    private final PersonagemRepository personagemRepository;
    private final ContaRiotService contaRiotService;

    public HomeController(PersonagemRepository personagemRepository,
                          ContaRiotService contaRiotService) {
        this.personagemRepository = personagemRepository;
        this.contaRiotService = contaRiotService;
    }

    @GetMapping("/")
    public String index(Model model,
                        HttpSession session,
                        @RequestParam(required = false) String aba) {
        model.addAttribute("listaPersonagens", personagemRepository.findAll());
        model.addAttribute("usuarioLogado", session.getAttribute(SESSAO_USUARIO));
        model.addAttribute("abaAtiva", "cadastro".equals(aba) ? "cadastro" : "login");

        if (!model.containsAttribute("contaRiot")) {
            model.addAttribute("contaRiot", new ContaRiot());
        }
        return "index";
    }

    @PostMapping("/entrar")
    public String fazerLogin(@ModelAttribute ContaRiot contaRiot,
                             HttpSession session,
                             RedirectAttributes redirect) {
        var conta = contaRiotService.autenticar(contaRiot.getNick(), contaRiot.getPassword());

        if (conta.isPresent()) {
            session.setAttribute(SESSAO_USUARIO, conta.get().getNick());
            return "redirect:/#cadastro";
        }

        redirect.addFlashAttribute("erro", "Nick ou senha invalidos");
        return "redirect:/?aba=login#cadastro";
    }

    @PostMapping("/cadastrar-conta")
    public String cadastrarConta(@Valid @ModelAttribute ContaRiot contaRiot,
                                 BindingResult resultado,
                                 RedirectAttributes redirect) {
        if (resultado.hasErrors()) {
            String mensagem = resultado.getFieldErrors().get(0).getDefaultMessage();
            redirect.addFlashAttribute("erro", mensagem);
            return "redirect:/?aba=cadastro#cadastro";
        }

        try {
            contaRiotService.cadastrar(contaRiot);
        } catch (IllegalArgumentException e) {
            redirect.addFlashAttribute("erro", e.getMessage());
            return "redirect:/?aba=cadastro#cadastro";
        }

        redirect.addFlashAttribute("sucesso", "Conta criada! Agora e so entrar.");
        return "redirect:/?aba=login#cadastro";
    }

    @PostMapping("/logout")
    public String fazerLogout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}