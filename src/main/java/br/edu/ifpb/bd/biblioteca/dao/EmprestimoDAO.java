package br.edu.ifpb.bd.biblioteca.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import br.edu.ifpb.bd.biblioteca.dto.EmprestimoDetalhadoDTO;
import br.edu.ifpb.bd.biblioteca.dto.UsuarioTotalEmprestimosDTO;
import br.edu.ifpb.bd.biblioteca.util.ConnectionFactory;

@Repository
public class EmprestimoDAO {

    /**
     * Item 1 — INNER JOIN em 4 tabelas (emprestimo, usuario, funcionario,
     * livro), com 2 filtros no WHERE, um deles usando LIKE.
     */
    public List<EmprestimoDetalhadoDTO> listarEmprestimosDetalhados() throws Exception {
        List<EmprestimoDetalhadoDTO> lista = new ArrayList<>();
        String sql = "SELECT e.data_emprestimo, e.status, u.nome AS nome_usuario, "
                + "f.nome AS nome_funcionario, l.titulo AS titulo_livro "
                + "FROM emprestimo e "
                + "INNER JOIN usuario u ON e.id_usuario = u.id_usuario "
                + "INNER JOIN funcionario f ON e.id_funcionario = f.id_funcionario "
                + "INNER JOIN livro l ON e.id_livro = l.id_livro "
                + "WHERE e.status LIKE '%Atrasado%' "
                + "AND u.cidade = 'João Pessoa'";

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new EmprestimoDetalhadoDTO(
                        rs.getDate("data_emprestimo").toLocalDate(),
                        rs.getString("status"),
                        rs.getString("nome_usuario"),
                        rs.getString("nome_funcionario"),
                        rs.getString("titulo_livro")
                ));
            }
        }
        return lista;
    }

    /**
     * Item 4 — JOIN + GROUP BY + HAVING, trazendo só os usuários que fizeram
     * mais de um empréstimo.
     */
    public List<UsuarioTotalEmprestimosDTO> listarUsuariosComMaisDeUmEmprestimo() throws Exception {
        List<UsuarioTotalEmprestimosDTO> lista = new ArrayList<>();
        String sql = "SELECT u.nome AS nome_usuario, COUNT(e.id_emprestimo) AS total_emprestimos "
                + "FROM emprestimo e "
                + "INNER JOIN usuario u ON e.id_usuario = u.id_usuario "
                + "GROUP BY u.nome "
                + "HAVING COUNT(e.id_emprestimo) > 1";

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new UsuarioTotalEmprestimosDTO(
                        rs.getString("nome_usuario"),
                        rs.getLong("total_emprestimos")
                ));
            }
        }
        return lista;
    }

}
