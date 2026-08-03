package br.edu.ifpb.bd.biblioteca.dto;

/**
 * DTO usado por LivroDAO.contarLivrosPorEditora() (Item 2).
 * JOIN entre livro e editora, com GROUP BY + COUNT + ORDER BY.
 */
public class LivroPorEditoraDTO {

    private String nomeEditora;
    private Long totalLivros;

    public LivroPorEditoraDTO() {
    }

    public LivroPorEditoraDTO(String nomeEditora, Long totalLivros) {
        this.nomeEditora = nomeEditora;
        this.totalLivros = totalLivros;
    }

    public String getNomeEditora() {
        return nomeEditora;
    }

    public void setNomeEditora(String nomeEditora) {
        this.nomeEditora = nomeEditora;
    }

    public Long getTotalLivros() {
        return totalLivros;
    }

    public void setTotalLivros(Long totalLivros) {
        this.totalLivros = totalLivros;
    }

}
