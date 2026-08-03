package br.edu.ifpb.bd.biblioteca.dto;

import java.time.LocalDate;

/**
 * DTO usado por EmprestimoDAO.listarEmprestimosDetalhados() (Item 1).
 * INNER JOIN em 4 tabelas: emprestimo, usuario, funcionario, livro.
 */
public class EmprestimoDetalhadoDTO {

    private LocalDate dataEmprestimo;
    private String status;
    private String nomeUsuario;
    private String nomeFuncionario;
    private String tituloLivro;

    public EmprestimoDetalhadoDTO() {
    }

    public EmprestimoDetalhadoDTO(LocalDate dataEmprestimo, String status, String nomeUsuario,
            String nomeFuncionario, String tituloLivro) {
        this.dataEmprestimo = dataEmprestimo;
        this.status = status;
        this.nomeUsuario = nomeUsuario;
        this.nomeFuncionario = nomeFuncionario;
        this.tituloLivro = tituloLivro;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getNomeFuncionario() {
        return nomeFuncionario;
    }

    public void setNomeFuncionario(String nomeFuncionario) {
        this.nomeFuncionario = nomeFuncionario;
    }

    public String getTituloLivro() {
        return tituloLivro;
    }

    public void setTituloLivro(String tituloLivro) {
        this.tituloLivro = tituloLivro;
    }

}
