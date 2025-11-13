package com.mycompany.iudgital_recursos_humanos.dao;

import com.mycompany.iudgital_recursos_humanos.config.ConnectionConfig;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TipoIdentificacionDao {
    
    private static final String GET_ALL = "SELECT * FROM tipo_identificacion ORDER BY nombre";
    
    public List<String[]> getAll() throws SQLException {
        List<String[]> tipos = new ArrayList<>();
        
        try (Connection connection = ConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(GET_ALL);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                String[] tipo = {
                    String.valueOf(rs.getInt("id_tipo_doc")),
                    rs.getString("nombre")
                };
                tipos.add(tipo);
            }
        }
        return tipos;
    }
}