package com.mycompany.iudgital_recursos_humanos.dao;

import com.mycompany.iudgital_recursos_humanos.config.ConnectionConfig;
import com.mycompany.iudgital_recursos_humanos.domain.Funcionario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDao {

    private static final String INSERT_FUNCIONARIO = "INSERT INTO funcionarios "
            + "(id_tipo_doc, numero_identificacion, nombres, apellidos, id_estado_civil, sexo, direccion, telefono, fecha_nacimiento) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String GET_ALL = "SELECT f.*, e.descripcion AS nombre_estado_civil "
            + "FROM funcionarios f "
            + "INNER JOIN estado_civil e ON f.id_estado_civil = e.id_estado_civil";

    private static final String GET_BY_ID = "SELECT f.*, e.descripcion AS nombre_estado_civil "
            + "FROM funcionarios f "
            + "INNER JOIN estado_civil e ON f.id_estado_civil = e.id_estado_civil "
            + "WHERE f.id_funcionario = ?";

    private static final String UPDATE_FUNCIONARIO = "UPDATE funcionarios SET "
            + "id_tipo_doc = ?, numero_identificacion = ?, nombres = ?, apellidos = ?, "
            + "id_estado_civil = ?, sexo = ?, direccion = ?, telefono = ?, fecha_nacimiento = ? "
            + "WHERE id_funcionario = ?";

    private static final String DELETE_FUNCIONARIO = "DELETE FROM funcionarios WHERE id_funcionario = ?";

    // ========================= MÉTODOS CRUD =============================

    public void create(Funcionario funcionario) throws SQLException {
        try (Connection connection = ConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(INSERT_FUNCIONARIO)) {

            ps.setInt(1, funcionario.getIdTipoDoc());
            ps.setString(2, funcionario.getNumeroIdentificacion());
            ps.setString(3, funcionario.getNombres());
            ps.setString(4, funcionario.getApellidos());
            ps.setInt(5, funcionario.getIdEstadoCivil());
            ps.setString(6, funcionario.getSexo());
            ps.setString(7, funcionario.getDireccion());
            ps.setString(8, funcionario.getTelefono());
            ps.setDate(9, Date.valueOf(funcionario.getFechaNacimiento()));

            ps.executeUpdate();
        }
    }

    public List<Funcionario> getAll() throws SQLException {
        List<Funcionario> funcionarios = new ArrayList<>();

        try (Connection connection = ConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(GET_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setIdFuncionario(rs.getInt("id_funcionario"));
                f.setIdTipoDoc(rs.getInt("id_tipo_doc"));
                f.setNumeroIdentificacion(rs.getString("numero_identificacion"));
                f.setNombres(rs.getString("nombres"));
                f.setApellidos(rs.getString("apellidos"));
                f.setIdEstadoCivil(rs.getInt("id_estado_civil"));
                f.setNombreEstadoCivil(rs.getString("nombre_estado_civil"));
                f.setSexo(rs.getString("sexo"));
                f.setDireccion(rs.getString("direccion"));
                f.setTelefono(rs.getString("telefono"));
                f.setFechaNacimiento(rs.getDate("fecha_nacimiento").toLocalDate());
                funcionarios.add(f);
            }
        }

        return funcionarios;
    }

    public Funcionario getById(int id) throws SQLException {
        Funcionario funcionario = null;

        try (Connection connection = ConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(GET_BY_ID)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    funcionario = new Funcionario();
                    funcionario.setIdFuncionario(rs.getInt("id_funcionario"));
                    funcionario.setIdTipoDoc(rs.getInt("id_tipo_doc"));
                    funcionario.setNumeroIdentificacion(rs.getString("numero_identificacion"));
                    funcionario.setNombres(rs.getString("nombres"));
                    funcionario.setApellidos(rs.getString("apellidos"));
                    funcionario.setIdEstadoCivil(rs.getInt("id_estado_civil"));
                    funcionario.setNombreEstadoCivil(rs.getString("nombre_estado_civil"));
                    funcionario.setSexo(rs.getString("sexo"));
                    funcionario.setDireccion(rs.getString("direccion"));
                    funcionario.setTelefono(rs.getString("telefono"));
                    funcionario.setFechaNacimiento(rs.getDate("fecha_nacimiento").toLocalDate());
                }
            }
        }

        return funcionario;
    }

    public void update(Funcionario funcionario) throws SQLException {
        try (Connection connection = ConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(UPDATE_FUNCIONARIO)) {

            ps.setInt(1, funcionario.getIdTipoDoc());
            ps.setString(2, funcionario.getNumeroIdentificacion());
            ps.setString(3, funcionario.getNombres());
            ps.setString(4, funcionario.getApellidos());
            ps.setInt(5, funcionario.getIdEstadoCivil());
            ps.setString(6, funcionario.getSexo());
            ps.setString(7, funcionario.getDireccion());
            ps.setString(8, funcionario.getTelefono());
            ps.setDate(9, Date.valueOf(funcionario.getFechaNacimiento()));
            ps.setInt(10, funcionario.getIdFuncionario());

            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection connection = ConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(DELETE_FUNCIONARIO)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
