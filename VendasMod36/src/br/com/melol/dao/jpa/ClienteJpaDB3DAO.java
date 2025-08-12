package br.com.melol.dao.jpa;

import br.com.melol.dao.generic.jpa.GenericJpaDB3DAO;
import br.com.melol.domain.jpa.ClienteJpa2;

public class ClienteJpaDB3DAO extends GenericJpaDB3DAO<ClienteJpa2, Long> implements IClienteJpaDAO<ClienteJpa2> {

    public ClienteJpaDB3DAO() {
        super(ClienteJpa2.class);
    }

}
