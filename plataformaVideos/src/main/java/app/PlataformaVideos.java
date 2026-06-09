/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package app;

/**
 *
 * @author Anna
 */
import subject.PlataformaStreaming;
import observer.Cliente;

public class PlataformaVideos {

    public static void main(String[] args) {
      
       System.out.println("=== PLATAFORMA DE STREAMING ===\n");
       
        PlataformaStreaming plataforma = new PlataformaStreaming("StreamFlix");
       
        Cliente ana = new Cliente("Ana");
        Cliente bruno = new Cliente("Bruno");
        Cliente carla = new Cliente("Carla");
        Cliente daniel = new Cliente("Daniel");
        Cliente elisa = new Cliente("Elisa");
        
        plataforma.registrarObserver(ana);
        plataforma.registrarObserver(bruno);
        plataforma.registrarObserver(carla);
        plataforma.registrarObserver(daniel);
        plataforma.registrarObserver(elisa);
        
        // Usuários se inscrevem nos gêneros e definem preferências
        System.out.println("--- INSCRICOES POR GENERO ---");
        
        // Ana: inscrita em Ação (quer notificação) e Anime (NÃO quer notificação)
        ana.inscreverGenero("Acao", true);
        ana.inscreverGenero("Anime", false);
        
        // Bruno: inscrito em Comédia (quer) e Terror (quer)
        bruno.inscreverGenero("Comedia", true);
        bruno.inscreverGenero("Terror", true);
        
        // Carla: inscrita em Ficção Científica (quer)
        carla.inscreverGenero("Ficcao Cientifica", true);
        
        // Daniel: inscrito em Ação (quer), Terror (NÃO quer), Anime (quer)
        daniel.inscreverGenero("Acao", true);
        daniel.inscreverGenero("Terror", false);
        daniel.inscreverGenero("Anime", true);
        
        // Elisa: inscrita em Comédia (NÃO quer)
        elisa.inscreverGenero("Comedia", false);
        
        // Adicionando filmes
        System.out.println("\n--- ADICIONANDO FILMES ---");
        plataforma.adicionarFilme("Missao Impossivel 7", "Acao");
        plataforma.adicionarFilme("Naruto", "Anime");
        plataforma.adicionarFilme("Se Beber, Nao Case 4", "Comedia");
        plataforma.adicionarFilme("Invocacao do Mal 4", "Terror");
        plataforma.adicionarFilme("Duna: Parte 2", "Ficcao Cientifica");
        
        // Demonstração de alteração de preferência
        System.out.println("\n--- ALTERANDO PREFERENCIA ---");
        daniel.alterarPreferenciaNotificacao("Anime", false);
        
        // Adiciona mais um filme de Acao
        plataforma.adicionarFilme("Velozes e Furiosos 10", "Acao");
        
        System.out.println("\n=== FIM DA SIMULACAO ===");
    }
}