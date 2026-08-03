package br.edu.ifpb.bd.biblioteca.dto;

/**
 * DTO usado por LivroDAO.listarLivrosPorAutorECategoria() (Item 1).
 * Mistura dados de livro, autor e categoria numa consulta só (INNER JOIN em
 * 4 tabelas: livro, autor_livro, autor, categoria).
 */
public class LivroAutorCategoriaDTO {

    private String titulo;
    private Integer anoPublicacao;
    private String nomeAutor;
    private String nomeCategoria;

    public LivroAutorCategoriaDTO() {
    }

    public LivroAutorCategoriaDTO(String titulo, Integer anoPublicacao, String nomeAutor, String nomeCategoria) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.nomeAutor = nomeAutor;
        this.nomeCategoria = nomeCategoria;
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

    public String getNomeAutor() {
        return nomeAutor;
    }

    public void setNomeAutor(String nomeAutor) {
        this.nomeAutor = nomeAutor;
    }

    public String getNomeCategoria() {
        return nomeCategoria;
    }

    public void setNomeCategoria(String nomeCategoria) {
        this.nomeCategoria = nomeCategoria;
    }

}
