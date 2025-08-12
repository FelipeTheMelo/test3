package br.com.melol.dao.jpa;

import br.com.melol.dao.generic.jpa.GenericJpaDB1DAO;
import br.com.melol.domain.jpa.ProdutoJpa;

public class ProdutoJpaDAO extends GenericJpaDB1DAO<ProdutoJpa, Long> implements IProdutoJpaDAO {

    public ProdutoJpaDAO() {
        super(ProdutoJpa.class);
    }

}
