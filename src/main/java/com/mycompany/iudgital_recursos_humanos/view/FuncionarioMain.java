package com.mycompany.iudgital_recursos_humanos.view;

import com.mycompany.iudgital_recursos_humanos.controller.FuncionarioController;
import com.mycompany.iudgital_recursos_humanos.domain.Funcionario;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FuncionarioMain extends javax.swing.JFrame {

    private final FuncionarioController funcionarioController;
    private static final String[] COLUMNS = {
        "ID", "TIPO DOC", "N° IDENTIFICACIÓN", "NOMBRES", "APELLIDOS",
        "ESTADO CIVIL", "SEXO", "DIRECCIÓN", "TELÉFONO", "FECHA NACIMIENTO"
    };
    private static final String FUNCIONARIOS = "-- FUNCIONARIOS --";
    private static final String SELECCIONE = "-- SELECCIONE --";

    public FuncionarioMain() {
        initComponents();
        funcionarioController = new FuncionarioController();
        listFuncionarios();
        addListener();
    }

    private void listFuncionarios() {
        cbxFuncionarios.removeAllItems();
        Funcionario f0 = new Funcionario();
        f0.setNombres(SELECCIONE);
        cbxFuncionarios.addItem(f0);
        tblFuncionarios.removeAll();

        DefaultTableModel model = new DefaultTableModel();
        for (String col : COLUMNS) {
            model.addColumn(col);
        }
        tblFuncionarios.setModel(model);

        try {
            List<Funcionario> funcionarios = funcionarioController.listarFuncionarios();


            if (funcionarios.isEmpty()) {
                return;
            }
            model.setRowCount(funcionarios.size());
            int row = 0;
            for (Funcionario f : funcionarios) {
                model.setValueAt(f.getIdFuncionario(), row, 0);
                model.setValueAt(f.getIdTipoDoc(), row, 1);
                model.setValueAt(f.getNumeroIdentificacion(), row, 2);
                model.setValueAt(f.getNombres(), row, 3);
                model.setValueAt(f.getApellidos(), row, 4);
                model.setValueAt(f.getNombreEstadoCivil(), row, 5);
                model.setValueAt(f.getSexo(), row, 6);
                model.setValueAt(f.getDireccion(), row, 7);
                model.setValueAt(f.getTelefono(), row, 8);
                model.setValueAt(f.getFechaNacimiento(), row, 9);
                cbxFuncionarios.addItem(f);
                row++;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void addListener() {
        cbxFuncionarios.addItemListener(event -> {
            Funcionario f = (Funcionario) event.getItem();
            if (f.getNombres().equals(SELECCIONE)) {
                clearFields();
            } else {
                txtIdFuncionario.setText(String.valueOf(f.getIdFuncionario()));
                txtTipoDoc.setText(String.valueOf(f.getIdTipoDoc()));
                txtNumIdent.setText(f.getNumeroIdentificacion());
                txtNombres.setText(f.getNombres());
                txtApellidos.setText(f.getApellidos());
                txtEstadoCivil.setText(f.getNombreEstadoCivil());
                txtSexo.setText(f.getSexo());
                txtDireccion.setText(f.getDireccion());
                txtTelefono.setText(f.getTelefono());
                txtFechaNac.setText(String.valueOf(f.getFechaNacimiento()));
            }
        });
    }

    private void clearFields() {
        txtIdFuncionario.setText("");
        txtTipoDoc.setText("");
        txtNumIdent.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtEstadoCivil.setText("");
        txtSexo.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtFechaNac.setText("");
    }

    // ------------------ EVENTOS DE BOTONES ------------------

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtNombres.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese nombres del funcionario");
            return;
        }

        Funcionario f = new Funcionario();
        f.setIdTipoDoc(Integer.parseInt(txtTipoDoc.getText()));
        f.setNumeroIdentificacion(txtNumIdent.getText().trim());
        f.setNombres(txtNombres.getText().trim());
        f.setApellidos(txtApellidos.getText().trim());
        f.setIdEstadoCivil(Integer.parseInt(txtEstadoCivil.getText()));
        f.setSexo(txtSexo.getText().trim());
        f.setDireccion(txtDireccion.getText().trim());
        f.setTelefono(txtTelefono.getText().trim());
        f.setFechaNacimiento(LocalDate.parse(txtFechaNac.getText().trim()));

        try {
            funcionarioController.crearFuncionario(f);

            JOptionPane.showMessageDialog(this, "Funcionario registrado con éxito");
            listFuncionarios();
            clearFields();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al registrar funcionario");
        }
    }

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtIdFuncionario.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un funcionario");
            return;
        }

        Funcionario f = new Funcionario();
        f.setIdFuncionario(Integer.parseInt(txtIdFuncionario.getText()));
        f.setIdTipoDoc(Integer.parseInt(txtTipoDoc.getText()));
        f.setNumeroIdentificacion(txtNumIdent.getText().trim());
        f.setNombres(txtNombres.getText().trim());
        f.setApellidos(txtApellidos.getText().trim());
        f.setIdEstadoCivil(Integer.parseInt(txtEstadoCivil.getText()));
        f.setSexo(txtSexo.getText().trim());
        f.setDireccion(txtDireccion.getText().trim());
        f.setTelefono(txtTelefono.getText().trim());
        f.setFechaNacimiento(LocalDate.parse(txtFechaNac.getText().trim()));

        try {
            funcionarioController.actualizarFuncionario(f);
            JOptionPane.showMessageDialog(this, "Funcionario actualizado con éxito");
            listFuncionarios();
            clearFields();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al actualizar funcionario");
        }
    }

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        if (txtIdFuncionario.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un funcionario");
            return;
        }

        int opt = JOptionPane.showConfirmDialog(this, "¿Desea eliminar este funcionario?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opt == JOptionPane.YES_OPTION) {
            try {
                funcionarioController.eliminarFuncionario(Integer.parseInt(txtIdFuncionario.getText()));
                JOptionPane.showMessageDialog(this, "Funcionario eliminado");
                listFuncionarios();
                clearFields();
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error al eliminar funcionario");
            }
        }
    }

    // ------------------ COMPONENTES ------------------

    @SuppressWarnings("unchecked")
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Gestión de Funcionarios");
        setSize(800, 600);
        setLayout(null);

        javax.swing.JLabel lblTitulo = new javax.swing.JLabel("Gestión de Funcionarios");
        lblTitulo.setBounds(300, 10, 300, 30);
        add(lblTitulo);

        cbxFuncionarios = new javax.swing.JComboBox<>();
        cbxFuncionarios.setBounds(50, 50, 300, 25);
        add(cbxFuncionarios);

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane();
        tblFuncionarios = new javax.swing.JTable();
        scrollPane.setViewportView(tblFuncionarios);
        scrollPane.setBounds(20, 300, 750, 200);
        add(scrollPane);

        // Campos
        txtIdFuncionario = new javax.swing.JTextField(); txtTipoDoc = new javax.swing.JTextField();
        txtNumIdent = new javax.swing.JTextField(); txtNombres = new javax.swing.JTextField();
        txtApellidos = new javax.swing.JTextField(); txtEstadoCivil = new javax.swing.JTextField();
        txtSexo = new javax.swing.JTextField(); txtDireccion = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField(); txtFechaNac = new javax.swing.JTextField();

        String[] labels = {"ID", "Tipo Doc", "Identificación", "Nombres", "Apellidos", "Estado Civil", "Sexo", "Dirección", "Teléfono", "Fecha Nac (YYYY-MM-DD)"};
        javax.swing.JTextField[] fields = {txtIdFuncionario, txtTipoDoc, txtNumIdent, txtNombres, txtApellidos, txtEstadoCivil, txtSexo, txtDireccion, txtTelefono, txtFechaNac};
        int y = 90;
        for (int i = 0; i < labels.length; i++) {
            javax.swing.JLabel l = new javax.swing.JLabel(labels[i]);
            l.setBounds(30, y, 130, 20);
            add(l);
            fields[i].setBounds(170, y, 200, 22);
            add(fields[i]);
            y += 25;
        }

        // Botones
        btnGuardar = new javax.swing.JButton("Guardar");
        btnActualizar = new javax.swing.JButton("Actualizar");
        btnEliminar = new javax.swing.JButton("Eliminar");

        btnGuardar.setBounds(450, 100, 120, 25);
        btnActualizar.setBounds(450, 140, 120, 25);
        btnEliminar.setBounds(450, 180, 120, 25);

        add(btnGuardar);
        add(btnActualizar);
        add(btnEliminar);

        // Eventos
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);
    }

    // Variables
    private javax.swing.JComboBox<Funcionario> cbxFuncionarios;
    private javax.swing.JTable tblFuncionarios;
    private javax.swing.JTextField txtIdFuncionario, txtTipoDoc, txtNumIdent, txtNombres, txtApellidos,
            txtEstadoCivil, txtSexo, txtDireccion, txtTelefono, txtFechaNac;
    private javax.swing.JButton btnGuardar, btnActualizar, btnEliminar;
}
