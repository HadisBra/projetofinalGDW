
// src/main/java/com/example/demo/Model/Repository/ProdutoRepository.java
package com.example.demo.Model.Repository;

import com.example.demo.Model.Entity.Produto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProdutoRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Produto produto) {
        entityManager.persist(produto);
    }


    public void update(Produto produto) {
        entityManager.merge(produto);
    }

    public Produto findById(Long id) {
        return entityManager.find(Produto.class, id);
    }

    public void delete(Long id) {
        Produto produto = findById(id);
        if (produto != null) {
            entityManager.remove(produto);
        }
    }

    public List<Produto> findAll() {
        return entityManager.createQuery("SELECT p FROM Produto p", Produto.class).getResultList();
    }

    public boolean existsByNome(String nome) {
        Long count = entityManager.createQuery("SELECT COUNT(p) FROM Produto p WHERE p.nome = :nome", Long.class)
                .setParameter("nome", nome)
                .getSingleResult();
        return count > 0;
    }
}