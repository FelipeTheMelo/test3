package br.com.melol.dao.jpa;

import br.com.melol.dao.generic.jpa.IGenericJapDAO;
import br.com.melol.domain.jpa.Persistente;

public interface IClienteJpaDAO<T extends Persistente> extends IGenericJapDAO<T, Long>{

}
