package br.edu.ifpb.bd.biblioteca.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifpb.bd.biblioteca.dao.CargoDAO;
import br.edu.ifpb.bd.biblioteca.model.Cargo;

@Controller
@RequestMapping("/cargos")
public class CargoController {

    private final CargoDAO cargoDAO;

    private static final String MENSAGEM_SUCESSO = "Operação realizada com sucesso!";
    private static final String MENSAGEM_ERRO = "Houve um erro ao realizar a operação.";
    private static final String NOME_VARIAVEL_MENSAGEM_SUCESSO = "mensagemSucesso";
    private static final String NOME_VARIAVEL_MENSAGEM_ERRO = "mensagemErro";

    public CargoController(CargoDAO cargoDAO) {
        this.cargoDAO = cargoDAO;
    }

    @GetMapping
    public String listar(Model model) throws Exception {
        model.addAttribute("cargos", cargoDAO.listar());
        return "listCargos";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("cargo", new Cargo());
        return "formCargo";
    }

    @PostMapping
    public String salvar(@ModelAttribute Cargo cargo, RedirectAttributes redirectAttributes) {
        try {
            if (cargo.getIdCargo() == null) {
                cargoDAO.salvar(cargo);
            } else {
                cargoDAO.atualizar(cargo);
            }
            redirectAttributes.addFlashAttribute(NOME_VARIAVEL_MENSAGEM_SUCESSO, MENSAGEM_SUCESSO);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(NOME_VARIAVEL_MENSAGEM_ERRO, MENSAGEM_ERRO);
            e.printStackTrace();
        }
        return "redirect:/cargos";
    }

    @GetMapping("/editar/{id}")
    public String encaminhaParaEdicao(@PathVariable Integer id, Model model) throws Exception {
        model.addAttribute("cargo", cargoDAO.buscar(id));
        return "editarCargo";
    }

    @GetMapping("/excluir/{id}")
    public String encaminhaParaExclusao(@PathVariable Integer id, Model model) throws Exception {
        model.addAttribute("cargo", cargoDAO.buscar(id));
        return "excluirCargo";
    }

    @PostMapping("/excluir")
    public String excluir(@ModelAttribute Cargo cargo, RedirectAttributes redirectAttributes) {
        try {
            cargoDAO.excluir(cargo.getIdCargo());
            redirectAttributes.addFlashAttribute(NOME_VARIAVEL_MENSAGEM_SUCESSO, MENSAGEM_SUCESSO);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(NOME_VARIAVEL_MENSAGEM_ERRO, MENSAGEM_ERRO);
            e.printStackTrace();
        }
        return "redirect:/cargos";
    }

}
