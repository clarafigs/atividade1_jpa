package br.edu.catolica.service;

import br.edu.catolica.domain.Tecnico;
import br.edu.catolica.domain.Time;
import br.edu.catolica.factory.JPAFactory;
import jakarta.persistence.EntityManager;

import java.util.List;

public class TecnicoService {

    public void salvar(Tecnico tecnico) {
        EntityManager em = JPAFactory.getEntityManager();
        em.getTransaction().begin();
        em.persist(tecnico);
        em.getTransaction().commit();
        em.close();
    }

    public void atualizar(Tecnico tecnico) {
        EntityManager em = JPAFactory.getEntityManager();
        em.getTransaction().begin();
        em.merge(tecnico);
        em.getTransaction().commit();
        em.close();
    }

    public void deletar(Tecnico tecnico) {
        EntityManager em = JPAFactory.getEntityManager();
        em.getTransaction().begin();
        Tecnico t = em.find(Tecnico.class, tecnico.getId());
        if (t != null) em.remove(t);
        em.getTransaction().commit();
        em.close();
    }


    public Tecnico buscarPorNome(String nome) {
        EntityManager em = JPAFactory.getEntityManager();
        Tecnico t = em.createQuery("SELECT t FROM Tecnico t WHERE t.nome = :nome", Tecnico.class)
                .setParameter("nome", nome)
                .getSingleResult();
        em.close();
        return t;
    }

    public List<Time> buscarTimeETodosJogadores(String nomeTecnico) {
        EntityManager em = JPAFactory.getEntityManager();
        List<Time> resultado = em.createQuery(
                        "SELECT t FROM Tecnico tec JOIN tec.time t JOIN FETCH t.jogadores WHERE tec.nome = :nome", Time.class)
                .setParameter("nome", nomeTecnico)
                .getResultList();
        em.close();
        return resultado;
    }

}

