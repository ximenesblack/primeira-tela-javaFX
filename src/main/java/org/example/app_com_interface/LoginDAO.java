package org.example.app_com_interface;
import org.example.app_com_interface.ConfigDatabase;

import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LoginDAO {
    public boolean autenticar(String nome, String senha) {
        String sql = "SELECT senha FROM usuarios WHERE nome = ?";


        try (Connection conn = ConfigDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                String senhaDoBanco = rs.getString("senha");
                if(senha.equals(senhaDoBanco))
                    return true; //senha correta
                else {
                    return false;//senha incorreta
                }
            }
        }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao autenticar usuário", e);
        }

        return false; // usuário não encontrado
    }

    // CREATE
    public void criar(String nome, String email,String senha) {
        String sql = "INSERT INTO usuarios (nome, email,senha) VALUES (?,?,?)";
        try (Connection conn = ConfigDatabase.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setString(2, email);
            stmt.setString(3,senha);
            stmt.executeUpdate();
            IO.println("Usuário criado!");
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao criar", e);
        }
    }

}
