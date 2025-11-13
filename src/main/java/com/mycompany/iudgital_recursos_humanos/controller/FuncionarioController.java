package com.mycompany.iudgital_recursos_humanos.controller;

import com.mycompany.iudgital_recursos_humanos.dao.FuncionarioDao;
import com.mycompany.iudgital_recursos_humanos.domain.Funcionario;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioController {

    private final FuncionarioDao funcionarioDao;

    public FuncionarioController() {
        funcionarioDao = new FuncionarioDao();
    }

    public List<Funcionario> listarFuncionarios() throws SQLException {
        return funcionarioDao.getAll();
    }

    public Funcionario obtenerFuncionarioPorId(int id) throws SQLException {
        return funcionarioDao.getById(id);
    }

    public void crearFuncionario(Funcionario funcionario) throws SQLException {
        funcionarioDao.create(funcionario);
    }

    public void actualizarFuncionario(Funcionario funcionario) throws SQLException {
        funcionarioDao.update(funcionario);
    }

    public void eliminarFuncionario(int id) throws SQLException {
        funcionarioDao.delete(id);
    }
}
