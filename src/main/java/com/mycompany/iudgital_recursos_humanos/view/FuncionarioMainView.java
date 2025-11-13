/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.iudgital_recursos_humanos.view;
import javax.swing.DefaultComboBoxModel;
import com.mycompany.iudgital_recursos_humanos.controller.FuncionarioController;
import com.mycompany.iudgital_recursos_humanos.dao.EstadoCivilDao;
import com.mycompany.iudgital_recursos_humanos.dao.TipoIdentificacionDao;
import com.mycompany.iudgital_recursos_humanos.domain.Funcionario;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class FuncionarioMainView extends javax.swing.JFrame {

   private final FuncionarioController funcionarioController;
   private DefaultTableModel modeloTabla;
    
    
    public FuncionarioMainView() {
        initComponents();
        funcionarioController = new FuncionarioController();
        cargarCombobox();
        listarFuncionarios();
        jTextField6.setEditable(false); 
    }
    
    

     private void listarFuncionarios() {
        try {
            List<Funcionario> funcionarios = funcionarioController.listarFuncionarios();

            modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Tipo Doc", "N° Identificación", "Nombres", "Apellidos",
                             "Estado Civil", "Sexo", "Dirección", "Teléfono", "Fecha Nacimiento"},
                0
            );

            for (Funcionario f : funcionarios) {
                modeloTabla.addRow(new Object[]{
                    f.getIdFuncionario(),
                    f.getIdTipoDoc(),
                    f.getNumeroIdentificacion(),
                    f.getNombres(),
                    f.getApellidos(),
                    f.getNombreEstadoCivil(),
                    f.getSexo(),
                    f.getDireccion(),
                    f.getTelefono(),
                    f.getFechaNacimiento()
                });
            }

            tblFuncionarios.setModel(modeloTabla);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al listar funcionarios");
        }
    }
    
     private void limpiarCampos() {
        cbxTipoDoc.setSelectedIndex(0);
        txtNumIdent.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtFechaNac.setText("");
        cbxEstadoCivil.setSelectedIndex(0);
        cbxSexo.setSelectedIndex(0);
        cbxFuncionarios.setSelectedIndex(0);
    }
     
     
    private void cargarCombobox() {
    try {
        
        cargarTipoIdentificacion();
        cargarTipoIdentificacionActualizar();  
        
        
        cargarEstadoCivil();
        cargarEstadoCivilActualizar();         
        
        
        cargarSexo();
        cargarSexoActualizar();                
        
        
        cargarFuncionariosEnCombo();
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error cargando datos: " + e.getMessage(), 
                                    "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    
private void cargarTipoIdentificacionActualizar() throws SQLException {
    TipoIdentificacionDao tipoDao = new TipoIdentificacionDao();
    List<String[]> tipos = tipoDao.getAll();
    
    DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
    model.addElement("-- Seleccione Tipo --");
    
    for (String[] tipo : tipos) {
        model.addElement(tipo[1]);
    }
    cbxTipoDocActualizar.setModel(model);  // Combo de la pestaña Actualizar
}

private void cargarEstadoCivilActualizar() throws SQLException {
    EstadoCivilDao estadoDao = new EstadoCivilDao();
    List<String[]> estados = estadoDao.getAll();
    
    DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
    model.addElement("-- Seleccione Estado Civil --");
    
    for (String[] estado : estados) {
        model.addElement(estado[1]);
    }
    cbxEstadoCivilActualizar.setModel(model);  // Combo de la pestaña Actualizar
}

private void cargarSexoActualizar() {
    DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
    model.addElement("-- Seleccione Sexo --");
    model.addElement("Masculino");
    model.addElement("Femenino");
    model.addElement("Otro");
    cbxSexoActualizar.setModel(model);  // Combo de la pestaña Actualizar
}
private void cargarTipoIdentificacion() throws SQLException {
        TipoIdentificacionDao tipoDao = new TipoIdentificacionDao();
        List<String[]> tipos = tipoDao.getAll();
        
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        model.addElement("-- Seleccione Tipo --");
        
        for (String[] tipo : tipos) {
            model.addElement(tipo[1]); // Mostrar el nombre
        }
        
        cbxTipoDoc.setModel(model);
    }

private void cargarEstadoCivil() throws SQLException {
        EstadoCivilDao estadoDao = new EstadoCivilDao();
        List<String[]> estados = estadoDao.getAll();
        
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        model.addElement("-- Seleccione Estado Civil --");
        
        for (String[] estado : estados) {
            model.addElement(estado[1]); // Mostrar la descripción
        }
        
        cbxEstadoCivil.setModel(model);
    }

private void cargarSexo() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        model.addElement("-- Seleccione Sexo --");
        model.addElement("Masculino");
        model.addElement("Femenino");
        model.addElement("Otro");
        
        cbxSexo.setModel(model);
    }

private void cargarFuncionariosEnCombo() throws SQLException {
    List<Funcionario> funcionarios = funcionarioController.listarFuncionarios();
    
    DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
    model.addElement("-- Seleccione Funcionario --");
    
    for (Funcionario f : funcionarios) {
        model.addElement(f.getIdFuncionario() + " - " + f.getNombres() + " " + f.getApellidos());
    }
    
    cbxFuncionarios.setModel(model);
    
    // AGREGAR ACTION LISTENER PARA CARGAR DATOS AUTOMÁTICAMENTE
    cbxFuncionarios.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            cbxFuncionariosActionPerformed(evt);
        }
    });
}


private void cbxFuncionariosActionPerformed(java.awt.event.ActionEvent evt) {                                            
    try {
        if (cbxFuncionarios.getSelectedIndex() > 0) {
            // Obtener el ID del funcionario seleccionado
            String seleccionado = (String) cbxFuncionarios.getSelectedItem();
            String idStr = seleccionado.split("\\s+")[0].replaceAll("[^0-9]", "");
            
            if (!idStr.isEmpty()) {
                int idFuncionario = Integer.parseInt(idStr);
                
                // Buscar el funcionario en la base de datos
                Funcionario funcionario = funcionarioController.obtenerFuncionarioPorId(idFuncionario);
                
                if (funcionario != null) {
                    // Llenar automáticamente el campo ID
                    jTextField6.setText(String.valueOf(funcionario.getIdFuncionario()));
                    
                    // También puedes cargar automáticamente los otros campos si quieres
                    cargarDatosFuncionarioEnFormulario(funcionario);
                }
            }
        } else {
            // Si seleccionan "-- Seleccione Funcionario --", limpiar campos
            jTextField6.setText("");
            limpiarCamposActualizar();
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al cargar datos del funcionario: " + e.getMessage());
    }
}

private void cargarDatosFuncionarioEnFormulario(Funcionario funcionario) {
    try {
        // Cargar datos en los campos de texto
        jTextField11.setText(funcionario.getNumeroIdentificacion());
        jTextField12.setText(funcionario.getNombres());
        jTextField13.setText(funcionario.getApellidos());
        jTextField16.setText(funcionario.getDireccion());
        jTextField17.setText(funcionario.getTelefono());
        jTextField18.setText(funcionario.getFechaNacimiento().toString());

        // Cargar ComboBox con los valores correctos usando los métodos auxiliares
        cargarComboConValorActualizar(cbxTipoDocActualizar, funcionario.getIdTipoDoc());
        cargarComboConValorActualizar(cbxEstadoCivilActualizar, funcionario.getIdEstadoCivil());
        cargarComboConValorSexo(cbxSexoActualizar, funcionario.getSexo());
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error al cargar datos en formulario: " + e.getMessage());
    }
}

private void cargarComboConValorActualizar(JComboBox<String> combo, int idBuscado) throws SQLException {
    for (int i = 0; i < combo.getItemCount(); i++) {
        String item = combo.getItemAt(i);
        if (combo == cbxTipoDocActualizar) {
            TipoIdentificacionDao tipoDao = new TipoIdentificacionDao();
            List<String[]> tipos = tipoDao.getAll();
            for (String[] tipo : tipos) {
                if (tipo[1].equals(item) && Integer.parseInt(tipo[0]) == idBuscado) {
                    combo.setSelectedIndex(i);
                    return;
                }
            }
        } else if (combo == cbxEstadoCivilActualizar) {
            EstadoCivilDao estadoDao = new EstadoCivilDao();
            List<String[]> estados = estadoDao.getAll();
            for (String[] estado : estados) {
                if (estado[1].equals(item) && Integer.parseInt(estado[0]) == idBuscado) {
                    combo.setSelectedIndex(i);
                    return;
                }
            }
        }
    }
}

private void cargarComboConValorSexo(JComboBox<String> combo, String sexo) {
    if ("M".equals(sexo)) {
        combo.setSelectedItem("Masculino");
    } else if ("F".equals(sexo)) {
        combo.setSelectedItem("Femenino");
    } else {
        combo.setSelectedItem("Otro");
    }
}


private void limpiarCamposActualizar() {
    jTextField11.setText("");
    jTextField12.setText("");
    jTextField13.setText("");
    jTextField16.setText("");
    jTextField17.setText("");
    jTextField18.setText("");
    cbxTipoDocActualizar.setSelectedIndex(0);
    cbxEstadoCivilActualizar.setSelectedIndex(0);
    cbxSexoActualizar.setSelectedIndex(0);
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jTextField6 = new javax.swing.JTextField();
        jTextField11 = new javax.swing.JTextField();
        jTextField12 = new javax.swing.JTextField();
        jTextField13 = new javax.swing.JTextField();
        jTextField16 = new javax.swing.JTextField();
        jTextField17 = new javax.swing.JTextField();
        jTextField18 = new javax.swing.JTextField();
        cbxFuncionarios = new javax.swing.JComboBox<>();
        cbxTipoDocActualizar = new javax.swing.JComboBox<>();
        cbxEstadoCivilActualizar = new javax.swing.JComboBox<>();
        cbxSexoActualizar = new javax.swing.JComboBox<>();
        btnActualizar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtNumIdent = new javax.swing.JTextField();
        txtNombres = new javax.swing.JTextField();
        txtApellidos = new javax.swing.JTextField();
        txtDireccion = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        txtFechaNac = new javax.swing.JTextField();
        cbxEstadoCivil = new javax.swing.JComboBox<>();
        cbxSexo = new javax.swing.JComboBox<>();
        btnGuardar = new javax.swing.JButton();
        cbxTipoDoc = new javax.swing.JComboBox<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblFuncionarios = new javax.swing.JTable();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Aplicacion recursos humanos");

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder("Digite el campo a modicar"));

        jLabel11.setText("Funcionarios");

        jLabel12.setText("ID");

        jLabel13.setText("Tipo_Identificacion");

        jLabel14.setText("Identificacion");

        jLabel15.setText("Nombres");

        jLabel16.setText("Apellidos");

        jLabel17.setText("Estado_civil");

        jLabel18.setText("Sexo");

        jLabel19.setText("Direccion");

        jLabel20.setText("Telefono");

        jLabel21.setText("F.Nacimiento");

        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(cbxSexoActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(43, 43, 43)
                                .addComponent(jTextField16, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(44, 44, 44))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel19)
                                .addGap(104, 104, 104)))
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField17, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20)
                            .addComponent(btnEliminar))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel21)
                            .addComponent(jTextField18, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11)
                            .addComponent(cbxFuncionarios, javax.swing.GroupLayout.PREFERRED_SIZE, 394, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(67, 67, 67))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(148, 148, 148)
                        .addComponent(btnActualizar))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(cbxEstadoCivilActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel18)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(25, 25, 25)
                                .addComponent(jLabel12))
                            .addComponent(jTextField6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbxTipoDocActualizar, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(41, 41, 41)
                                .addComponent(jLabel14)
                                .addGap(43, 43, 43)
                                .addComponent(jLabel15)
                                .addGap(36, 36, 36))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel4Layout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addComponent(jTextField11)
                                .addGap(18, 18, 18)
                                .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(28, 28, 28)))
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField13, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addComponent(jLabel16)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel17)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbxFuncionarios, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jLabel13)
                    .addComponent(jLabel14)
                    .addComponent(jLabel15)
                    .addComponent(jLabel16))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbxTipoDocActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(75, 75, 75)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(jLabel18)
                    .addComponent(jLabel20)
                    .addComponent(jLabel21))
                .addGap(10, 10, 10)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbxSexoActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cbxEstadoCivilActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnActualizar)
                    .addComponent(btnEliminar))
                .addContainerGap(117, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 7, Short.MAX_VALUE))
        );

        jTabbedPane2.addTab("Actualizar Eliminar", jPanel2);

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Digite los datos para funcionario"));

        jLabel2.setText("Tipo_identificacion");

        jLabel3.setText("Identificacion");

        jLabel4.setText("Nombres");

        jLabel5.setText("Apellidos");

        jLabel6.setText("Estado_Civil");

        jLabel7.setText("Sexo");

        jLabel8.setText("Direccion");

        jLabel9.setText("Telefono");

        jLabel10.setText("Fecha_Nacimiento");

        txtNumIdent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNumIdentActionPerformed(evt);
            }
        });

        btnGuardar.setText("GUARDAR");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addComponent(cbxTipoDoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(22, 22, 22)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addGap(60, 60, 60)
                                        .addComponent(jLabel4))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(txtNumIdent, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(48, 48, 48)
                                        .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addComponent(cbxEstadoCivil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                        .addGap(12, 12, 12)
                                        .addComponent(cbxSexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(40, 40, 40)
                                        .addComponent(jLabel7)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel8)
                                        .addGap(39, 39, 39)))))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(26, 26, 26)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtTelefono, javax.swing.GroupLayout.DEFAULT_SIZE, 78, Short.MAX_VALUE)
                                    .addComponent(txtApellidos)))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(39, 39, 39)
                                .addComponent(jLabel5))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(43, 43, 43)
                                .addComponent(jLabel9))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(txtFechaNac, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(157, 157, 157)
                        .addComponent(btnGuardar)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbxTipoDoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNumIdent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbxEstadoCivil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbxSexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnGuardar)
                        .addContainerGap())
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtFechaNac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(12, Short.MAX_VALUE))))
        );

        tblFuncionarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(tblFuncionarios);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 630, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(98, Short.MAX_VALUE))
        );

        jTabbedPane2.addTab("Funcionarios", jPanel1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jTabbedPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 636, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(247, 247, 247)
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 599, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
         try {
        if (txtNombres.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese nombres del funcionario");
            return;
        }

        // Validar que se seleccionaron opciones válidas
        if (cbxTipoDoc.getSelectedIndex() == 0 || cbxEstadoCivil.getSelectedIndex() == 0 || 
            cbxSexo.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Seleccione todas las opciones del formulario");
            return;
        }

        // Validar fecha de nacimiento
        if (txtFechaNac.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la fecha de nacimiento");
            return;
        }

        Funcionario f = new Funcionario();
        
        // Obtener IDs reales de los combos
        f.setIdTipoDoc(obtenerIdTipoDocSeleccionado());
        f.setIdEstadoCivil(obtenerIdEstadoCivilSeleccionado());
        
        f.setNumeroIdentificacion(txtNumIdent.getText().trim());
        f.setNombres(txtNombres.getText().trim());
        f.setApellidos(txtApellidos.getText().trim());
        
        // Convertir sexo a formato de base de datos (M, F, O)
        String sexoSeleccionado = (String) cbxSexo.getSelectedItem();
        String sexo = "O"; // Por defecto
        if ("Masculino".equals(sexoSeleccionado)) sexo = "M";
        else if ("Femenino".equals(sexoSeleccionado)) sexo = "F";
        f.setSexo(sexo);
        
        f.setDireccion(txtDireccion.getText().trim());
        f.setTelefono(txtTelefono.getText().trim());
        
        // MEJOR SOLUCIÓN: Manejar múltiples formatos de fecha
        String fechaTexto = txtFechaNac.getText().trim();
        LocalDate fechaNacimiento = parseFecha(fechaTexto);
        
        if (fechaNacimiento == null) {
            JOptionPane.showMessageDialog(this, 
                "Formato de fecha inválido. Use:\n" +
                "• DD/MM/AAAA (ej: 15/05/1990)\n" + 
                "• AAAA-MM-DD (ej: 1990-05-15)\n" +
                "• DD-MM-AAAA (ej: 15-05-1990)");
            return;
        }
        
        // Validar que la fecha sea razonable (no futura y persona mayor de 14 años)
        LocalDate hoy = LocalDate.now();
        if (fechaNacimiento.isAfter(hoy)) {
            JOptionPane.showMessageDialog(this, "La fecha de nacimiento no puede ser futura");
            return;
        }
        
        if (fechaNacimiento.isAfter(hoy.minusYears(14))) {
            JOptionPane.showMessageDialog(this, "El funcionario debe tener al menos 14 años");
            return;
        }
        
        f.setFechaNacimiento(fechaNacimiento);

        funcionarioController.crearFuncionario(f);
        JOptionPane.showMessageDialog(this, "Funcionario registrado con éxito");
        listarFuncionarios();
        limpiarCampos();
        
        
        cargarFuncionariosEnCombo();

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error al registrar funcionario: " + e.getMessage());
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Datos inválidos: " + e.getMessage());
    }
}


private LocalDate parseFecha(String fechaTexto) {
    try {
        
        if (fechaTexto.matches("\\d{1,2}/\\d{1,2}/\\d{4}")) {
            String[] partes = fechaTexto.split("/");
            int dia = Integer.parseInt(partes[0]);
            int mes = Integer.parseInt(partes[1]);
            int anio = Integer.parseInt(partes[2]);
            return LocalDate.of(anio, mes, dia);
        }
        
        else if (fechaTexto.matches("\\d{4}-\\d{1,2}-\\d{1,2}")) {
            return LocalDate.parse(fechaTexto);
        }
        
        else if (fechaTexto.matches("\\d{1,2}-\\d{1,2}-\\d{4}")) {
            String[] partes = fechaTexto.split("-");
            int dia = Integer.parseInt(partes[0]);
            int mes = Integer.parseInt(partes[1]);
            int anio = Integer.parseInt(partes[2]);
            return LocalDate.of(anio, mes, dia);
        }
        
        else if (fechaTexto.matches("\\d{8}")) {
            int dia = Integer.parseInt(fechaTexto.substring(0, 2));
            int mes = Integer.parseInt(fechaTexto.substring(2, 4));
            int anio = Integer.parseInt(fechaTexto.substring(4, 8));
            return LocalDate.of(anio, mes, dia);
        }
    } catch (Exception e) {
        
        return null;
    }
    return null;
}


 private int obtenerIdTipoDocSeleccionado() throws SQLException {
        TipoIdentificacionDao tipoDao = new TipoIdentificacionDao();
        List<String[]> tipos = tipoDao.getAll();
        String seleccionado = (String) cbxTipoDoc.getSelectedItem();
        
        for (String[] tipo : tipos) {
            if (tipo[1].equals(seleccionado)) {
                return Integer.parseInt(tipo[0]);
            }
        }
        return -1;
    }

private int obtenerIdEstadoCivilSeleccionado() throws SQLException {
    EstadoCivilDao estadoDao = new EstadoCivilDao();
    List<String[]> estados = estadoDao.getAll();
    String seleccionado = (String) cbxEstadoCivil.getSelectedItem();
    
    for (String[] estado : estados) {
        if (estado[1].equals(seleccionado)) {
            return Integer.parseInt(estado[0]);
        }
    }
    return -1;
    }//GEN-LAST:event_btnGuardarActionPerformed

private int obtenerIdTipoDocSeleccionadoActualizar() throws SQLException {
    TipoIdentificacionDao tipoDao = new TipoIdentificacionDao();
    List<String[]> tipos = tipoDao.getAll();
    String seleccionado = (String) cbxTipoDocActualizar.getSelectedItem();
    
    if (seleccionado == null || seleccionado.equals("-- Seleccione Tipo --")) {
        return -1;
    }
    
    for (String[] tipo : tipos) {
        if (tipo[1].equals(seleccionado)) {
            return Integer.parseInt(tipo[0]);
        }
    }
    return -1;
}

private int obtenerIdEstadoCivilSeleccionadoActualizar() throws SQLException {
    EstadoCivilDao estadoDao = new EstadoCivilDao();
    List<String[]> estados = estadoDao.getAll();
    String seleccionado = (String) cbxEstadoCivilActualizar.getSelectedItem();
    
    if (seleccionado == null || seleccionado.equals("-- Seleccione Estado Civil --")) {
        return -1;
    }
    
    for (String[] estado : estados) {
        if (estado[1].equals(seleccionado)) {
            return Integer.parseInt(estado[0]);
        }
    }
    return -1;
}
    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
          try {
        if (cbxFuncionarios.getSelectedIndex() == 0 || cbxFuncionarios.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un funcionario para actualizar.");
            return;
        }

        Funcionario f = new Funcionario();

        // Obtener ID del funcionario seleccionado
        Object seleccionado = cbxFuncionarios.getSelectedItem();
        String valor = seleccionado.toString().trim();
        String idStr = valor.split("\\s+")[0].replaceAll("[^0-9]", "");
        if (!idStr.isEmpty()) {
            f.setIdFuncionario(Integer.parseInt(idStr));
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo obtener el ID del funcionario.");
            return;
        }

        // CORREGIR: Obtener IDs reales de los combos de ACTUALIZAR
        f.setIdTipoDoc(obtenerIdTipoDocSeleccionadoActualizar());
        f.setIdEstadoCivil(obtenerIdEstadoCivilSeleccionadoActualizar());

        f.setNumeroIdentificacion(jTextField11.getText().trim());
        f.setNombres(jTextField12.getText().trim());
        f.setApellidos(jTextField13.getText().trim());

        // Convertir sexo para la pestaña Actualizar
        String sexoSeleccionado = (String) cbxSexoActualizar.getSelectedItem();
        String sexo = "O";
        if ("Masculino".equals(sexoSeleccionado)) sexo = "M";
        else if ("Femenino".equals(sexoSeleccionado)) sexo = "F";
        f.setSexo(sexo);

        f.setDireccion(jTextField16.getText().trim());
        f.setTelefono(jTextField17.getText().trim());
        
        // Manejar fecha de nacimiento
        String fechaTexto = jTextField18.getText().trim();
        LocalDate fechaNacimiento = parseFecha(fechaTexto);
        
        if (fechaNacimiento == null) {
            JOptionPane.showMessageDialog(this, 
                "Formato de fecha inválido. Use:\n" +
                "• DD/MM/AAAA (ej: 15/05/1990)\n" + 
                "• AAAA-MM-DD (ej: 1990-05-15)\n" +
                "• DD-MM-AAAA (ej: 15-05-1990)");
            return;
        }
        f.setFechaNacimiento(fechaNacimiento);

        funcionarioController.actualizarFuncionario(f);
        JOptionPane.showMessageDialog(this, "Funcionario actualizado con éxito.");

        listarFuncionarios();
        limpiarCampos();
        cbxFuncionarios.setSelectedIndex(0);

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error al actualizar funcionario: " + e.getMessage());
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Datos inválidos: " + e.getMessage());
    }
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
         try {
        
        if (cbxFuncionarios.getSelectedIndex() == 0 || cbxFuncionarios.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un funcionario para eliminar.");
            return;
        }

        
        int idFuncionario;
        Object seleccionado = cbxFuncionarios.getSelectedItem();
        if (seleccionado instanceof Funcionario) {
            idFuncionario = ((Funcionario) seleccionado).getIdFuncionario();
        } else {
            
            String valor = seleccionado.toString().trim();
            String idStr = valor.split("\\s+")[0].replaceAll("[^0-9]", "");
            if (!idStr.isEmpty()) {
                idFuncionario = Integer.parseInt(idStr);
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo obtener el ID del funcionario.");
                return;
            }
        }

        
        int opt = JOptionPane.showConfirmDialog(this, "¿Desea eliminar este funcionario?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opt == JOptionPane.YES_OPTION) {
            funcionarioController.eliminarFuncionario(idFuncionario);
            JOptionPane.showMessageDialog(this, "Funcionario eliminado con éxito.");
            listarFuncionarios();
            limpiarCampos();
            cbxFuncionarios.setSelectedIndex(0); // volver al estado inicial
        }

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error al eliminar funcionario: " + e.getMessage());
    }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void txtNumIdentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNumIdentActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNumIdentActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FuncionarioMainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FuncionarioMainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FuncionarioMainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FuncionarioMainView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FuncionarioMainView().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JComboBox<String> cbxEstadoCivil;
    private javax.swing.JComboBox<String> cbxEstadoCivilActualizar;
    private javax.swing.JComboBox<String> cbxFuncionarios;
    private javax.swing.JComboBox<String> cbxSexo;
    private javax.swing.JComboBox<String> cbxSexoActualizar;
    private javax.swing.JComboBox<String> cbxTipoDoc;
    private javax.swing.JComboBox<String> cbxTipoDocActualizar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField13;
    private javax.swing.JTextField jTextField16;
    private javax.swing.JTextField jTextField17;
    private javax.swing.JTextField jTextField18;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTable tblFuncionarios;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtFechaNac;
    private javax.swing.JTextField txtNombres;
    private javax.swing.JTextField txtNumIdent;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
