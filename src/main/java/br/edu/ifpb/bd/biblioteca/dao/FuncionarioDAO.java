package br.edu.ifpb.bd.biblioteca.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import br.edu.ifpb.bd.biblioteca.dto.CargoMediaSalarialDTO;
import br.edu.ifpb.bd.biblioteca.model.Funcionario;
import br.edu.ifpb.bd.biblioteca.util.ConnectionFactory;

@Repository
public class FuncionarioDAO {

    public void salvar(Funcionario funcionario) throws Exception {
        String sql = "INSERT INTO funcionario (nome, salario, id_cargo) VALUES (?, ?, ?)";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, funcionario.getNome());
            ps.setInt(2, funcionario.getSalario());
            ps.setInt(3, funcionario.getIdCargo());
            ps.execute();
        }
    }

    public List<Funcionario> listar() throws Exception {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM funcionario";
        try (Connection c = ConnectionFactory.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Funcionario(
                        rs.getInt("id_funcionario"),
                        rs.getString("nome"),
                        rs.getInt("salario"),
                        rs.getInt("id_cargo")
                ));
            }
        }
        return lista;
    }

    
    public List<Object[]> listarFuncionariosComCargo() throws Exception {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT f.id_funcionario, f.nome AS nome_funcionario, f.salario, " +
                "c.nome AS nome_cargo FROM funcionario f " +
                "INNER JOIN cargo c ON f.id_cargo = c.id_cargo";
        try (Connection c = ConnectionFactory.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Object[]{
                        rs.getInt("id_funcionario"),
                        rs.getString("nome_funcionario"),
                        rs.getInt("salario"),
                        rs.getString("nome_cargo")
                });
            }
        }
        return lista;
    }

    /**
     * Item 2 (Parte 3) — JOIN entre funcionario e cargo, com GROUP BY + AVG +
     * COUNT + ORDER BY.
     */
    public List<CargoMediaSalarialDTO> listarMediaSalarioPorCargo() throws Exception {
        List<CargoMediaSalarialDTO> lista = new ArrayList<>();
        String sql = "SELECT c.nome AS nome_cargo, AVG(f.salario) AS media_salario, "
                + "COUNT(f.id_funcionario) AS qtd_funcionarios "
                + "FROM funcionario f "
                + "INNER JOIN cargo c ON f.id_cargo = c.id_cargo "
                + "GROUP BY c.nome "
                + "ORDER BY media_salario DESC";

        try (Connection c = ConnectionFactory.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new CargoMediaSalarialDTO(
                        rs.getString("nome_cargo"),
                        rs.getBigDecimal("media_salario"),
                        rs.getLong("qtd_funcionarios")
                ));
            }
        }
        return lista;
    }

    public Funcionario buscar(Integer id) throws Exception {
        String sql = "SELECT * FROM funcionario WHERE id_funcionario = ?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Funcionario(
                        rs.getInt("id_funcionario"),
                        rs.getString("nome"),
                        rs.getInt("salario"),
                        rs.getInt("id_cargo")
                );
            }
        }
        return null;
    }

    public void atualizar(Funcionario funcionario) throws Exception {
        String sql = "UPDATE funcionario SET nome = ?, salario = ?, id_cargo = ? WHERE id_funcionario = ?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, funcionario.getNome());
            ps.setInt(2, funcionario.getSalario());
            ps.setInt(3, funcionario.getIdCargo());
            ps.setInt(4, funcionario.getIdFuncionario());
            ps.execute();
        }
    }

    public void excluir(Integer id) throws Exception {
        String sql = "DELETE FROM funcionario WHERE id_funcionario = ?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.execute();
        }
    }

}
