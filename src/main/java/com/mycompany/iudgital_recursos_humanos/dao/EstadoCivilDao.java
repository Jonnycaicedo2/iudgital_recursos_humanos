package com.mycompany.iudgital_recursos_humanos.dao;

import com.mycompany.iudgital_recursos_humanos.config.ConnectionConfig;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstadoCivilDao {
    
    private static final String GET_ALL = "SELECT * FROM estado_civil ORDER BY descripcion";
    
    public List<String[]> getAll() throws SQLException {
        List<String[]> estados = new ArrayList<>();
        
        try (Connection connection = ConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(GET_ALL);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                String[] estado = {
                    String.valueOf(rs.getInt("id_estado_civil")),
                    rs.getString("descripcion")
                };
                estados.add(estado);
            }
        }
        return estados;
    }
}