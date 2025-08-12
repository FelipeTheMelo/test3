package br.com.melol.dao.jpa;

import br.com.melol.dao.generic.jpa.GenericJpaDB1DAO;
import br.com.melol.domain.jpa.ClienteJpa;

public class ClienteJpaDAO extends GenericJpaDB1DAO<ClienteJpa, Long> implements IClienteJpaDAO<ClienteJpa> {

    public ClienteJpaDAO() {
        super(ClienteJpa.class);
    }

}
