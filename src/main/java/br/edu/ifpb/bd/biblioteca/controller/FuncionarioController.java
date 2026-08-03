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
import br.edu.ifpb.bd.biblioteca.dao.FuncionarioDAO;
import br.edu.ifpb.bd.biblioteca.model.Funcionario;

@Controller
@RequestMapping("/funcionarios")
public class FuncionarioController {

    private final FuncionarioDAO funcionarioDAO;
    private final CargoDAO cargoDAO;

    private static final String MENSAGEM_SUCESSO = "Operação realizada com sucesso!";
    private static final String MENSAGEM_ERRO = "Houve um erro ao realizar a operação.";
    private static final String NOME_VARIAVEL_MENSAGEM_SUCESSO = "mensagemSucesso";
    private static final String NOME_VARIAVEL_MENSAGEM_ERRO = "mensagemErro";

    public FuncionarioController(FuncionarioDAO funcionarioDAO, CargoDAO cargoDAO) {
        this.funcionarioDAO = funcionarioDAO;
        this.cargoDAO = cargoDAO;
    }

    @GetMapping
    public String listar(Model model) throws Exception {
        model.addAttribute("funcionarios", funcionarioDAO.listar());
        return "listFuncionarios";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("funcionario", new Funcionario());
        try {
            model.addAttribute("cargos", cargoDAO.listar());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "formFuncionario";
    }

    @PostMapping
    public String salvar(@ModelAttribute Funcionario funcionario, RedirectAttributes redirectAttributes) {
        try {
            if (funcionario.getIdFuncionario() == null) {
                funcionarioDAO.salvar(funcionario);
            } else {
                funcionarioDAO.atualizar(funcionario);
            }
            redirectAttributes.addFlashAttribute(NOME_VARIAVEL_MENSAGEM_SUCESSO, MENSAGEM_SUCESSO);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(NOME_VARIAVEL_MENSAGEM_ERRO, MENSAGEM_ERRO);
            e.printStackTrace();
        }
        return "redirect:/funcionarios";
    }

    @GetMapping("/editar/{id}")
    public String encaminhaParaEdicao(@PathVariable Integer id, Model model) throws Exception {
        model.addAttribute("funcionario", funcionarioDAO.buscar(id));
        try {
            model.addAttribute("cargos", cargoDAO.listar());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "editarFuncionario";
    }

    @GetMapping("/excluir/{id}")
    public String encaminhaParaExclusao(@PathVariable Integer id, Model model) throws Exception {
        model.addAttribute("funcionario", funcionarioDAO.buscar(id));
        return "excluirFuncionario";
    }

    @PostMapping("/excluir")
    public String excluir(@ModelAttribute Funcionario funcionario, RedirectAttributes redirectAttributes) {
        try {
            funcionarioDAO.excluir(funcionario.getIdFuncionario());
            redirectAttributes.addFlashAttribute(NOME_VARIAVEL_MENSAGEM_SUCESSO, MENSAGEM_SUCESSO);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(NOME_VARIAVEL_MENSAGEM_ERRO, MENSAGEM_ERRO);
            e.printStackTrace();
        }
        return "redirect:/funcionarios";
    }

    @GetMapping("/listarComCargo")
    public String listarComCargo(Model model) throws Exception {
        model.addAttribute("funcionariosComCargo", funcionarioDAO.listarFuncionariosComCargo());
        return "listFuncionariosComCargo";
    }

}
