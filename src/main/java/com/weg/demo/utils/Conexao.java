package com.weg.demo.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static String URL = "jdbc:mysql://localhost:3306/atividadeTeste?useSSL=false&serverTimezone=UTC";
    private static String USUARIO = "root";
    private static String SENHA = "mysqlPW";

    public static Connection conectar()throws SQLException{
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

}
