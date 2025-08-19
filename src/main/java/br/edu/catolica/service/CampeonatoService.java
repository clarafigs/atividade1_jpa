package br.edu.catolica.service;

import br.edu.catolica.domain.Campeonato;
import br.edu.catolica.domain.Time;
import br.edu.catolica.factory.JPAFactory;
import jakarta.persistence.EntityManager;

import java.util.List;

public class CampeonatoService {

    public void salvar(Campeonato campeonato) {
        EntityManager em = JPAFactory.getEntityManager();
        em.getTransaction().begin();
        em.persist(campeonato);
        em.getTransaction().commit();
        em.close();
    }

    public void atualizar(Campeonato campeonato) {
        EntityManager em = JPAFactory.getEntityManager();
        em.getTransaction().begin();
        em.merge(campeonato);
        em.getTransaction().commit();
        em.close();
    }

    public void deletar(Campeonato campeonato) {
        EntityManager em = JPAFactory.getEntityManager();
        em.getTransaction().begin();
        Campeonato c = em.find(Campeonato.class, campeonato.getId());
        if (c != null) em.remove(c);
        em.getTransaction().commit();
        em.close();
    }


    public Campeonato buscarPorNome(String nome) {
        EntityManager em = JPAFactory.getEntityManager();
        Campeonato c = em.createQuery("SELECT c FROM Campeonato c WHERE c.nome = :nome", Campeonato.class)
                .setParameter("nome", nome)
                .getSingleResult();
        em.close();
        return c;
    }

    public List<Time> buscarTimesPorCampeonato(String nomeCampeonato) {
        EntityManager em = JPAFactory.getEntityManager();
        Campeonato c = em.createQuery(
                        "SELECT c FROM Campeonato c JOIN FETCH c.times WHERE c.nome = :nome", Campeonato.class)
                .setParameter("nome", nomeCampeonato)
                .getSingleResult();
        em.close();
        return c.getTimes();
    }
}

