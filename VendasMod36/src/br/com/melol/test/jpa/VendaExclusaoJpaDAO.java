package br.com.melol.test.jpa;

import br.com.melol.dao.jpa.IVendaJpaDAO;
import br.com.melol.domain.jpa.VendaJpa;
import br.com.melol.exceptions.DAOException;
import br.com.melol.exceptions.MaisDeUmRegistroException;
import br.com.melol.exceptions.TableException;
import br.com.melol.exceptions.TipoChaveNaoEncontradaException;

import java.util.Collection;
import java.util.List;

public class VendaExclusaoJpaDAO implements IVendaJpaDAO {
    @Override
    public void finalizarVenda(VendaJpa venda) throws TipoChaveNaoEncontradaException, DAOException {

    }

    @Override
    public void cancelarVenda(VendaJpa venda) throws TipoChaveNaoEncontradaException, DAOException {

    }

    @Override
    public VendaJpa consultarComCollection(Long id) {
        return null;
    }

    @Override
    public VendaJpa cadastrar(VendaJpa entity) throws TipoChaveNaoEncontradaException, DAOException {
        return null;
    }

    @Override
    public void excluir(VendaJpa entity) throws DAOException {

    }

    @Override
    public VendaJpa alterar(VendaJpa entity) throws TipoChaveNaoEncontradaException, DAOException {
        return null;
    }

    @Override
    public VendaJpa consultar(Long id) throws MaisDeUmRegistroException, TableException, DAOException {
        return null;
    }

    @Override
    public Collection<VendaJpa> buscarTodos() throws DAOException {
        return List.of();
    }
}
