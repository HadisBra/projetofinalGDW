package com.example.demo.Model.Repository;

import com.example.demo.Model.Entity.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ClienteRepository {

    @PersistenceContext
    private EntityManager entityManager;


    public void save(Cliente cliente) {
        entityManager.persist(cliente);
    }

    public void update(Cliente cliente) {
        entityManager.merge(cliente);
    }

    public Cliente findById(Long id) {
        return entityManager.find(Cliente.class, id);
    }

    public void delete(Long id) {
        Cliente cliente = findById(id);
        if (cliente != null) {
            entityManager.remove(cliente);
        }
    }

    public List<Cliente> findAll() {
        return entityManager.createQuery("SELECT c FROM Cliente c", Cliente.class).getResultList();
    }

    public boolean existsByNome(String nome) {
        Long count = entityManager.createQuery("SELECT COUNT(c) FROM Cliente c WHERE c.nome = :nome", Long.class)
                .setParameter("nome", nome)
                .getSingleResult();
        return count > 0;
    }
}