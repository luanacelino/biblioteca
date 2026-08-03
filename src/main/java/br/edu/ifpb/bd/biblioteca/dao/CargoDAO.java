package br.edu.ifpb.bd.biblioteca.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import br.edu.ifpb.bd.biblioteca.model.Cargo;
import br.edu.ifpb.bd.biblioteca.util.ConnectionFactory;

@Repository
public class CargoDAO {

    public void salvar(Cargo cargo) throws Exception {
        String sql = "INSERT INTO cargo (nome) VALUES (?)";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cargo.getNome());
            ps.execute();
        }
    }

    public List<Cargo> listar() throws Exception {
        List<Cargo> lista = new ArrayList<>();
        String sql = "SELECT * FROM cargo";
        try (Connection c = ConnectionFactory.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Cargo(
                        rs.getInt("id_cargo"),
                        rs.getString("nome")
                ));
            }
        }
        return lista;
    }

    public Cargo buscar(Integer id) throws Exception {
        String sql = "SELECT * FROM cargo WHERE id_cargo = ?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Cargo(
                        rs.getInt("id_cargo"),
                        rs.getString("nome")
                );
            }
        }
        return null;
    }

    public void atualizar(Cargo cargo) throws Exception {
        String sql = "UPDATE cargo SET nome = ? WHERE id_cargo = ?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cargo.getNome());
            ps.setInt(2, cargo.getIdCargo());
            ps.execute();
        }
    }

    public void excluir(Integer id) throws Exception {
        String sql = "DELETE FROM cargo WHERE id_cargo = ?";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.execute();
        }
    }

}
