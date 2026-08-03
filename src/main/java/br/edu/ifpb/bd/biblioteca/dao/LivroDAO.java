package br.edu.ifpb.bd.biblioteca.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import br.edu.ifpb.bd.biblioteca.dto.LivroAutorCategoriaDTO;
import br.edu.ifpb.bd.biblioteca.dto.LivroNuncaEmprestadoDTO;
import br.edu.ifpb.bd.biblioteca.dto.LivroPorEditoraDTO;
import br.edu.ifpb.bd.biblioteca.util.ConnectionFactory;

@Repository
public class LivroDAO {

    /**
     * Item 1 — INNER JOIN em 4 tabelas (livro, autor_livro, autor, categoria),
     * com 2 filtros no WHERE, um deles usando LIKE.
     */
    public List<LivroAutorCategoriaDTO> listarLivrosPorAutorECategoria() throws Exception {
        List<LivroAutorCategoriaDTO> lista = new ArrayList<>();
        String sql = "SELECT l.titulo, l.ano_publicacao, a.nome AS nome_autor, c.nome_categoria "
                + "FROM livro l "
                + "INNER JOIN autor_livro al ON l.id_livro = al.id_livro "
                + "INNER JOIN autor a ON al.id_autor = a.id_autor "
                + "INNER JOIN categoria c ON l.id_categoria = c.id_categoria "
                + "WHERE c.nome_categoria LIKE '%Ficção%' "
                + "AND l.ano_publicacao > 2000";

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new LivroAutorCategoriaDTO(
                        rs.getString("titulo"),
                        rs.getInt("ano_publicacao"),
                        rs.getString("nome_autor"),
                        rs.getString("nome_categoria")
                ));
            }
        }
        return lista;
    }

    /**
     * Item 2 — JOIN entre livro e editora, com GROUP BY + COUNT + ORDER BY.
     */
    public List<LivroPorEditoraDTO> contarLivrosPorEditora() throws Exception {
        List<LivroPorEditoraDTO> lista = new ArrayList<>();
        String sql = "SELECT ed.nome AS nome_editora, COUNT(l.id_livro) AS total_livros "
                + "FROM livro l "
                + "INNER JOIN editora ed ON l.id_editora = ed.id_editora "
                + "GROUP BY ed.nome "
                + "ORDER BY total_livros DESC";

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new LivroPorEditoraDTO(
                        rs.getString("nome_editora"),
                        rs.getLong("total_livros")
                ));
            }
        }
        return lista;
    }

    /**
     * Item 3 — LEFT JOIN entre livro e emprestimo, com WHERE + ORDER BY,
     * trazendo os livros que nunca foram emprestados.
     */
    public List<LivroNuncaEmprestadoDTO> listarLivrosNuncaEmprestados() throws Exception {
        List<LivroNuncaEmprestadoDTO> lista = new ArrayList<>();
        String sql = "SELECT l.titulo, l.ano_publicacao "
                + "FROM livro l "
                + "LEFT JOIN emprestimo e ON l.id_livro = e.id_livro "
                + "WHERE e.id_livro IS NULL "
                + "ORDER BY l.titulo";

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new LivroNuncaEmprestadoDTO(
                        rs.getString("titulo"),
                        rs.getInt("ano_publicacao")
                ));
            }
        }
        return lista;
    }

}
