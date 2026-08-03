package br.edu.ifpb.bd.biblioteca.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifpb.bd.biblioteca.dao.EmprestimoDAO;
import br.edu.ifpb.bd.biblioteca.dao.FuncionarioDAO;
import br.edu.ifpb.bd.biblioteca.dao.LivroDAO;

/**
 * Parte 3 do projeto: 6 consultas SQL, cada uma com sua própria tela.
 *
 * Integrante 1: livrosPorAutorECategoria (Item 1), livrosPorEditora (Item 2),
 * livrosNuncaEmprestados (Item 3).
 *
 * Integrante 2: emprestimosDetalhados (Item 1), mediaSalarioPorCargo (Item 2),
 * usuariosComMaisDeUmEmprestimo (Item 4).
 */
@Controller
@RequestMapping("/relatorios")
public class RelatorioController {

    private final LivroDAO livroDAO;
    private final EmprestimoDAO emprestimoDAO;
    private final FuncionarioDAO funcionarioDAO;

    public RelatorioController(LivroDAO livroDAO, EmprestimoDAO emprestimoDAO, FuncionarioDAO funcionarioDAO) {
        this.livroDAO = livroDAO;
        this.emprestimoDAO = emprestimoDAO;
        this.funcionarioDAO = funcionarioDAO;
    }

    // ---------- Integrante 1 ----------

    @GetMapping("/livros-por-autor-categoria")
    public String livrosPorAutorECategoria(Model model) throws Exception {
        model.addAttribute("livros", livroDAO.listarLivrosPorAutorECategoria());
        return "listLivrosAutorCategoria";
    }

    @GetMapping("/livros-por-editora")
    public String livrosPorEditora(Model model) throws Exception {
        model.addAttribute("editoras", livroDAO.contarLivrosPorEditora());
        return "listLivrosPorEditora";
    }

    @GetMapping("/livros-nunca-emprestados")
    public String livrosNuncaEmprestados(Model model) throws Exception {
        model.addAttribute("livros", livroDAO.listarLivrosNuncaEmprestados());
        return "listLivrosNuncaEmprestados";
    }

    // ---------- Integrante 2 ----------

    @GetMapping("/emprestimos-detalhados")
    public String emprestimosDetalhados(Model model) throws Exception {
        model.addAttribute("emprestimos", emprestimoDAO.listarEmprestimosDetalhados());
        return "listEmprestimosDetalhados";
    }

    @GetMapping("/media-salario-por-cargo")
    public String mediaSalarioPorCargo(Model model) throws Exception {
        model.addAttribute("cargos", funcionarioDAO.listarMediaSalarioPorCargo());
        return "listMediaSalarioPorCargo";
    }

    @GetMapping("/usuarios-mais-de-um-emprestimo")
    public String usuariosComMaisDeUmEmprestimo(Model model) throws Exception {
        model.addAttribute("usuarios", emprestimoDAO.listarUsuariosComMaisDeUmEmprestimo());
        return "listUsuariosMaisEmprestimos";
    }

}
