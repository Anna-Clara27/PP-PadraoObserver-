/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package subject;

/**
 *
 * @author Anna
 */
import observer.Observer;
import java.util.*;
import observer.Cliente;

public class PlataformaStreaming implements Subject{
    
    private String nome;
    private List<Observer> observers;
    private Map<String, List<String>> catalogo;
    
    public PlataformaStreaming(String nome) {
        this.nome = nome;
        this.observers = new ArrayList<>();
        this.catalogo = new HashMap<>();
        
        // Inicializa os gêneros
        String[] generos = {"Acao", "Comedia", "Terror", "Anime", "Ficcao Cientifica"};
        for (String genero : generos) {
            catalogo.put(genero, new ArrayList<>());
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Observer> getObservers() {
        return observers;
    }

    public void setObservers(List<Observer> observers) {
        this.observers = observers;
    }

    public Map<String, List<String>> getCatalogo() {
        return catalogo;
    }

    public void setCatalogo(Map<String, List<String>> catalogo) {
        this.catalogo = catalogo;
    }
    
    @Override
    public void registrarObserver(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }
    
    @Override
    public void removerObserver(Observer observer) {
        observers.remove(observer);
    }
    
    @Override
    public void notificarObservers(String mensagem, String genero) {
        for (Observer observer : observers) {
            observer.update(mensagem, genero);
        }
    }
    
    public void adicionarFilme(String titulo, String genero) {
        if (catalogo.containsKey(genero)) {
            catalogo.get(genero).add(titulo);
            System.out.println("\nNOVO FILME: '" + titulo + "' - Genero: " + genero);
            
            // Notifica apenas usuários inscritos neste gênero
            String mensagem = "Novo filme '" + titulo + "' disponivel no genero " + genero;
            for (Observer observer : observers) {
                Cliente usuario = (Cliente) observer;
                if (usuario.isInscritoNoGenero(genero)) {
                    usuario.update(mensagem, genero);
                }
            }
        } else {
            System.out.println("Genero invalido: " + genero);
        }
    }
}
