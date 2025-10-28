package com.uniajc.mvn.modelo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.uniajc.mvn.modelo.ConexionDatabase;
import com.uniajc.mvn.modelo.Estudiante;
import com.uniajc.mvn.modelo.Cursos;
import com.uniajc.mvn.modelo.Profesor;  

public class Nota {
    private int id;
    private String estudiante;
    private String curso;
    private double valor;

    public Nota(int id, String estudiante, String curso, double valor) {
        this.id = id;
        this.estudiante = estudiante;
        this.curso = curso;
        this.valor = valor;
    }

    public Nota() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getEstudiante() { return estudiante; }
    public void setEstudiante(String estudiante) { this.estudiante = estudiante; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    // Metodos para insertar nota en la base de datos
    public static void insertarNota(Nota nota) {
        Connection connection = ConexionDatabase.getConnection();
        String sql = "INSERT INTO nota (estudiante, curso, valor) VALUES (?, ?, ?)";
        
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, nota.getEstudiante());
            preparedStatement.setString(2, nota.getCurso());
            preparedStatement.setDouble(3, nota.getValor());
            preparedStatement.executeUpdate();
            System.out.println("Nota insertada: " + nota.getEstudiante() + " - " + nota.getCurso() + " (" + nota.getValor() + ")");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // Metodo para eliminar nota de la base de datos
    public static void eliminarNota(String estudiante, String curso) {
        Connection connection = ConexionDatabase.getConnection();
        String sql = "DELETE FROM nota WHERE estudiante = ? AND curso = ?";
        
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, estudiante);
            preparedStatement.setString(2, curso);
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Nota eliminada: " + estudiante + " - " + curso);
            } else {
                System.out.println("No se encontró la nota para eliminar: " + estudiante + " - " + curso);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }   
    // Metodo para actualizar nota en la base de datos
    public static void actualizarNota(String estudiante, String curso, double nuevoValor) {
        Connection connection = ConexionDatabase.getConnection();
        String sql = "UPDATE nota SET valor = ? WHERE estudiante = ? AND curso = ?";
        
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setDouble(1, nuevoValor);
            preparedStatement.setString(2, estudiante);
            preparedStatement.setString(3, curso);
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Nota actualizada: " + estudiante + " - " + curso + " (" + nuevoValor + ")");
            } else {
                System.out.println("No se encontró la nota para actualizar: " + estudiante + " - " + curso);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}




