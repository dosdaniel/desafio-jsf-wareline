package br.com.exemplo.repository;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import br.com.exemplo.entities.Produto;
import br.com.exemplo.util.NegocioException;

@Stateless
public class ProdutoRepository {

	@PersistenceContext(unitName = "jsf-pu")
	private EntityManager entityManager;
	
	public List<Produto> listarTodos(){
		return entityManager.createQuery("SELECT p FROM Produto p", Produto.class).getResultList();
	}
	
	public Produto listarPorId (Long id) {
		return entityManager.find(Produto.class, id);
	}
	
	public void salvar (Produto produto) throws NegocioException {
        if(produto.getNome().length() > 60){
            throw new NegocioException("O nome do produto não pode exceder 60 caracteres.");
        }

		if(produto.getId() == null) {
			entityManager.persist(produto);
		} else {
			entityManager.merge(produto);
		}
	}
	
	public void remover (Produto produto) throws NegocioException {
		Produto p = entityManager.find(Produto.class, produto.getId());
		
		if(p == null) {
			throw new NegocioException("Este produto já foi excluído.");
		}

        entityManager.remove(p);
	}
	
	public List<Produto> filtro(Long filtroId, String filtroNome, Boolean filtroAtivo) {
        StringBuilder jpql = new StringBuilder("SELECT p FROM Produto p WHERE p.id is not null ");

        if (filtroId != null) {
            jpql.append("AND p.id = :id ");
        }
        if (filtroNome != null && !filtroNome.isEmpty()) {
            jpql.append("AND LOWER(p.nome) LIKE :nome ");
        }
        if (filtroAtivo != null) {
            jpql.append("AND p.ativo = :ativo ");
        }

        TypedQuery<Produto> query = entityManager.createQuery(jpql.toString(), Produto.class);

        if (filtroId != null) {
            query.setParameter("id", filtroId);
        }
        if (filtroNome != null && !filtroNome.isEmpty()) {
            query.setParameter("nome", "%" + filtroNome.toLowerCase() + "%");
        }
        if (filtroAtivo != null) {
            query.setParameter("ativo", filtroAtivo);
        }

        return query.getResultList();
	}
}
