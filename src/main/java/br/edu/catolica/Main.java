package br.edu.catolica;

import br.edu.catolica.domain.*;
import br.edu.catolica.service.*;
import java.time.LocalDate;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // Criar serviços
        TimeService timeService = new TimeService();
        JogadorService jogadorService = new JogadorService();
        TecnicoService tecnicoService = new TecnicoService();
        CampeonatoService campeonatoService = new CampeonatoService();

        // ---------- CRIAÇÃO DE ENTIDADES ----------

        // 1. Criar Time
        Time flamengo = new Time();
        flamengo.setNome("Flamengo");
        timeService.salvar(flamengo);

        // 2. Criar Técnico
        Tecnico tecnico = new Tecnico();
        tecnico.setNome("Paulo Sousa");
        tecnico.setTime(flamengo);
        tecnicoService.salvar(tecnico); // salva primeiro o técnico
        flamengo.setTecnico(tecnico);

        // 3. Criar Jogadores
        Jogador j1 = new Jogador();
        j1.setNome("Gabriel");
        j1.setPosicao("Atacante");
        j1.setStatus("Titular");
        j1.setTime(flamengo);
        jogadorService.salvar(j1);

        Jogador j2 = new Jogador();
        j2.setNome("Rafael");
        j2.setPosicao("Goleiro");
        j2.setStatus("Reserva");
        j2.setTime(flamengo);
        jogadorService.salvar(j2);

        flamengo.setJogadores(Arrays.asList(j1, j2));
        timeService.atualizar(flamengo); // atualiza a lista de jogadores e técnico

        // 4. Criar Campeonato
        Campeonato brasileirao = new Campeonato();
        brasileirao.setNome("Brasileirão 2025");
        brasileirao.setInicio(LocalDate.of(2025, 5, 1));
        brasileirao.setFim(LocalDate.of(2025, 12, 10));
        campeonatoService.salvar(brasileirao);

        // Relacionar Time com Campeonato
        flamengo.setCampeonatos(Arrays.asList(brasileirao));
        brasileirao.setTimes(Arrays.asList(flamengo));
        timeService.atualizar(flamengo);
        campeonatoService.atualizar(brasileirao);

        // ---------- CONSULTAS ----------

        System.out.println("\n--- Consultas ---\n");

        // 1. Consultar um time por nome
        Time t1 = timeService.buscarPorNome("Flamengo");
        System.out.println("Time por nome: " + t1.getNome());

        // 2. Consultar um time pelo nome do jogador
        Time t2 = timeService.buscarPorNomeDoJogador("Gabriel");
        System.out.println("Time pelo nome do jogador Gabriel: " + t2.getNome());

        // 3. Consultar os campeonatos que o time participa
        System.out.println("Campeonatos do time Flamengo:");
        for (Campeonato c : timeService.buscarCampeonatosDoTime("Flamengo")) {
            System.out.println(" - " + c.getNome());
        }

        // 4. Consultar equipes que participam de um campeonato
        System.out.println("Times no campeonato Brasileirão 2025:");
        for (Time t : campeonatoService.buscarTimesPorCampeonato("Brasileirão 2025")) {
            System.out.println(" - " + t.getNome());
        }

        // 5. Consultar jogador por nome
        Jogador jNome = jogadorService.buscarPorNome("Gabriel");
        System.out.println("Jogador buscado por nome: " + jNome.getNome() + ", Status: " + jNome.getStatus());

        // 6. Consultar jogadores por status
        System.out.println("Jogadores com status 'Titular':");
        for (Jogador j : jogadorService.buscarPorStatus("Titular")) {
            System.out.println(" - " + j.getNome());
        }

        // 7. Consultar jogadores por equipe
        System.out.println("Jogadores do time Flamengo:");
        for (Jogador j : jogadorService.buscarPorTime("Flamengo")) {
            System.out.println(" - " + j.getNome());
        }

        // 8. Consultar o time que o técnico treina trazendo todos os jogadores
        System.out.println("Time treinado pelo técnico Paulo Sousa:");
        for (Time t : tecnicoService.buscarTimeETodosJogadores("Paulo Sousa")) {
            System.out.println("Time: " + t.getNome());
            System.out.println("Jogadores:");
            for (Jogador j : t.getJogadores()) {
                System.out.println(" - " + j.getNome());
            }
        }

        System.out.println("\nTodas as consultas realizadas com sucesso!");
    }
}



