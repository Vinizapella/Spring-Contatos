package com.weg.demo.repository;

import com.weg.demo.model.Contato;
import com.weg.demo.utils.Conexao;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ContatoRepository {

    public Contato cadastrarContato(Contato contato)throws SQLException {
        String sql = """
                INSERT INTO contatos(
                nome,
                numero)
                VALUES
                (?, ?)
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getNumero());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()){
                contato.setId(rs.getInt(1));
                return contato;
            }

        }
        return null;

    }

    public List<Contato>contatos()throws SQLException {
        String sql = """
                SELECT
                id,
                nome,
                numero
                FROM
                contatos
                """;
        List<Contato>contatos = new ArrayList<>();
        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)){
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String numero = rs.getString("numero");
                Contato contato = new Contato(id, nome, numero);
                contatos.add(contato);
            }
        }
        return contatos;
    }

    public void atualiza(Contato contato)throws SQLException{
        String sql = """
                UPDATE
                contatos
                SET
                nome = ?,
                numero = ?
                WHERE
                id = ?
                """;

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getNumero());
            stmt.setInt(3, contato.getId());
            stmt.executeUpdate();
        }
    }


    public void deletar(int id)throws SQLException{
        String sql = """
                DELETE
                FROM
                contatos
                WHERE
                id = ?
                """;
        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, id);

            stmt.executeUpdate();
        }
    }

    public Contato buscarContato(int id)throws SQLException{
        String sql = """
                SELECT
                id,
                nome,
                numero
                FROM
                contatos
                WHERE
                id = ?
                """;
        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()){
                int identidade = rs.getInt("id");
                String nome = rs.getString("nome");
                String numero = rs.getString("numero");
                Contato contato = new Contato(identidade, nome, numero);
                return contato;
            }
            return null;
        }
    }
}
