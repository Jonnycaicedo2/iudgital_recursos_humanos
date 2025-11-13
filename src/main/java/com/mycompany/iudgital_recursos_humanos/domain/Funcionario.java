
package com.mycompany.iudgital_recursos_humanos.domain;

import java.time.LocalDate;

public class Funcionario {

    private int idFuncionario;
    private int idTipoDoc;
    private int idEstadoCivil;
    private String numeroIdentificacion;
    private String nombres;
    private String apellidos;
    private String sexo;
    private String direccion;
    private String telefono;
    private LocalDate fechaNacimiento;
    private String nombreTipoDoc;
    private String nombreEstadoCivil;

    public Funcionario() {}

    // Getters y Setters
    public int getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(int idFuncionario) { this.idFuncionario = idFuncionario; }

    public int getIdTipoDoc() { return idTipoDoc; }
    public void setIdTipoDoc(int idTipoDoc) { this.idTipoDoc = idTipoDoc; }

    public int getIdEstadoCivil() { return idEstadoCivil; }
    public void setIdEstadoCivil(int idEstadoCivil) { this.idEstadoCivil = idEstadoCivil; }

    public String getNumeroIdentificacion() { return numeroIdentificacion; }
    public void setNumeroIdentificacion(String numeroIdentificacion) { this.numeroIdentificacion = numeroIdentificacion; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getNombreTipoDoc() { return nombreTipoDoc; }
    public void setNombreTipoDoc(String nombreTipoDoc) { this.nombreTipoDoc = nombreTipoDoc; }

    public String getNombreEstadoCivil() { return nombreEstadoCivil; }
    public void setNombreEstadoCivil(String nombreEstadoCivil) { this.nombreEstadoCivil = nombreEstadoCivil; }

    @Override
    public String toString() {
        return nombres + " " + apellidos;
    }
}