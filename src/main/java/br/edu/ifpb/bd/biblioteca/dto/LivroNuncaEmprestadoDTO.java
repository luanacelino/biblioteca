package br.edu.ifpb.bd.biblioteca.dto;

/**
 * DTO usado por LivroDAO.listarLivrosNuncaEmprestados() (Item 3).
 * LEFT JOIN entre livro e emprestimo, filtrando quem nunca aparece emprestado.
 */
public class LivroNuncaEmprestadoDTO {

    private String titulo;
    private Integer anoPublicacao;

    public LivroNuncaEmprestadoDTO() {
    }

    public LivroNuncaEmprestadoDTO(String titulo, Integer anoPublicacao) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

}
