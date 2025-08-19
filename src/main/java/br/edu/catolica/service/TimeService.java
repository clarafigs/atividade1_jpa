package br.edu.catolica.service;

import br.edu.catolica.domain.Campeonato;
import br.edu.catolica.domain.Time;
import br.edu.catolica.factory.JPAFactory;
import jakarta.persistence.EntityManager;

import java.util.List;

public class TimeService {

    public void salvar(Time time) {
        EntityManager em = JPAFactory.getEntityManager();
        em.getTransaction().begin();
        em.persist(time);
        em.getTransaction().commit();
        em.close();
    }

    public void atualizar(Time time) {
        EntityManager em = JPAFactory.getEntityManager();
        em.getTransaction().begin();
        em.merge(time);
        em.getTransaction().commit();
        em.close();
    }

    public Time buscarPorNome(String nome) {
        EntityManager em = JPAFactory.getEntityManager();
        Time t = em.createQuery("SELECT t FROM Time t WHERE t.nome = :nome", Time.class)
                .setParameter("nome", nome)
                .getSingleResult();
        em.close();
        return t;
    }

    public Time buscarPorNomeDoJogador(String nomeJogador) {
        EntityManager em = JPAFactory.getEntityManager();
        List<Time> times = em.createQuery(
                        "SELECT j.time FROM Jogador j WHERE j.nome = :nome", Time.class)
                .setParameter("nome", nomeJogador)
                .getResultList();
        em.close();
        return times.isEmpty() ? null : times.get(0);
    }


    public List<Campeonato> buscarCampeonatosDoTime(String nomeTime) {
        EntityManager em = JPAFactory.getEntityManager();
        Time t = em.createQuery("SELECT t FROM Time t JOIN FETCH t.campeonatos WHERE t.nome = :nome", Time.class)
                .setParameter("nome", nomeTime)
                .getSingleResult();
        em.close();
        return t.getCampeonatos();
    }
}


