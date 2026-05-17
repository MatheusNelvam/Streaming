package br.ufpb.streaming.app;

import br.ufpb.streaming.model.*;

public class Main {
    public static void main(String[] args) {
        // Criando uma região
        Regiao regiao = new Regiao(1, "Brasil", "Brasil");
        
        // Criando uma conta
        Conta conta = new Conta(1, "usuario@email.com", "senha123", regiao);
        conta.criarConta();
        
        // Criando um perfil
        Perfil perfil = new Perfil(1, "Perfil Principal");
        conta.adicionarPerfil(perfil);
        
        // Criando um filme
        Filme filme = new Filme(1, "Interestelar", "Uma jornada épica pelo espaço", 10,
                169, "Christopher Nolan", 2014, "Warner Bros", "Inglês");
        filme.reproduzir();
        
        // Criando uma série
        Serie serie = new Serie(2, "Breaking Bad", "Um professor de química se torna traficante", 16,
                "Vince Gilligan", 2008, StatusSerie.FINALIZADA);
        
        // Criando uma temporada
        Temporada temporada = new Temporada(1, "Temporada 1", 2008);
        
        // Criando um episódio
        Episodio episodio = new Episodio(1, "Piloto", 58, "Um homem enfrenta uma doença fatal",
                java.time.LocalDate.of(2008, 1, 20));
        
        temporada.adicionarEpisodio(episodio);
        episodio.reproduzir();
        
        System.out.println("\nAplicação executada com sucesso!");
    }
}
