package br.com.melol.dao.jpa;

import br.com.melol.dao.generic.jpa.GenericJpaDB2DAO;
import br.com.melol.domain.jpa.ClienteJpa;

public class ClienteJpaDB2DAO extends GenericJpaDB2DAO<ClienteJpa, Long> implements IClienteJpaDAO<ClienteJpa> {

    public ClienteJpaDB2DAO() {
        super(ClienteJpa.class);
    }

}
