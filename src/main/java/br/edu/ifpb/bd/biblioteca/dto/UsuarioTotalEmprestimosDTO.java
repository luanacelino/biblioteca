package br.edu.ifpb.bd.biblioteca.dto;

/**
 * DTO usado por EmprestimoDAO.listarUsuariosComMaisDeUmEmprestimo() (Item 4).
 * JOIN + GROUP BY + HAVING.
 */
public class UsuarioTotalEmprestimosDTO {

    private String nomeUsuario;
    private Long totalEmprestimos;

    public UsuarioTotalEmprestimosDTO() {
    }

    public UsuarioTotalEmprestimosDTO(String nomeUsuario, Long totalEmprestimos) {
        this.nomeUsuario = nomeUsuario;
        this.totalEmprestimos = totalEmprestimos;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public Long getTotalEmprestimos() {
        return totalEmprestimos;
    }

    public void setTotalEmprestimos(Long totalEmprestimos) {
        this.totalEmprestimos = totalEmprestimos;
    }

}
