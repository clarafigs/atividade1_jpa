package br.edu.catolica.service;

import br.edu.catolica.domain.Jogador;
import br.edu.catolica.domain.Time;
import br.edu.catolica.factory.JPAFactory;
import jakarta.persistence.EntityManager;

import java.util.List;

public class JogadorService {

    public void salvar(Jogador jogador) {
        EntityManager em = JPAFactory.getEntityManager();
        em.getTransaction().begin();
        em.persist(jogador);
        em.getTransaction().commit();
        em.close();
    }

    public void atualizar(Jogador jogador) {
        EntityManager em = JPAFactory.getEntityManager();
        em.getTransaction().begin();
        em.merge(jogador);
        em.getTransaction().commit();
        em.close();
    }

    public void deletar(Jogador jogador) {
        EntityManager em = JPAFactory.getEntityManager();
        em.getTransaction().begin();
        Jogador j = em.find(Jogador.class, jogador.getId());
        if (j != null) em.remove(j);
        em.getTransaction().commit();
        em.close();
    }



    public Jogador buscarPorNome(String nome) {
        EntityManager em = JPAFactory.getEntityManager();
        Jogador j = em.createQuery("SELECT j FROM Jogador j WHERE j.nome = :nome", Jogador.class)
                .setParameter("nome", nome)
                .getSingleResult();
        em.close();
        return j;
    }

    public List<Jogador> buscarPorStatus(String status) {
        EntityManager em = JPAFactory.getEntityManager();
        List<Jogador> jogadores = em.createQuery("SELECT j FROM Jogador j WHERE j.status = :status", Jogador.class)
                .setParameter("status", status)
                .getResultList();
        em.close();
        return jogadores;
    }

    public List<Jogador> buscarPorTime(String nomeTime) {
        EntityManager em = JPAFactory.getEntityManager();
        List<Jogador> jogadores = em.createQuery(
                        "SELECT j FROM Jogador j WHERE j.time.nome = :nome", Jogador.class)
                .setParameter("nome", nomeTime)
                .getResultList();
        em.close();
        return jogadores;
    }
}
