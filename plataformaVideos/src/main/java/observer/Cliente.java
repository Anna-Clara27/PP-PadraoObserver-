/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

/**
 *
 * @author Anna
 */
import java.util.HashMap;
import java.util.Map;

public class Cliente implements Observer{
    
    private String nome;
    private Map<String, Boolean> preferenciasNotificacao;  // se quer receber notificação (true/false)
    
    public Cliente(String nome) {
        this.nome = nome;
        this.preferenciasNotificacao = new HashMap<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Map<String, Boolean> getPreferenciasNotificacao() {
        return preferenciasNotificacao;
    }

    public void setPreferenciasNotificacao(Map<String, Boolean> preferenciasNotificacao) {
        this.preferenciasNotificacao = preferenciasNotificacao;
    }
    
    public void inscreverGenero(String genero, boolean receberNotificacao) {
        if (!preferenciasNotificacao.containsKey(genero)) {
            preferenciasNotificacao.put(genero, receberNotificacao);
            String status = receberNotificacao ? "RECEBERA notificacoes" : "NAO RECEBERA notificacoes";
            System.out.println(nome + " se inscreveu no genero " + genero + " e " + status);
        }
    }
    
    public void alterarPreferenciaNotificacao(String genero, boolean receberNotificacao) {
        if (preferenciasNotificacao.containsKey(genero)) {
            preferenciasNotificacao.put(genero, receberNotificacao);
            String status = receberNotificacao ? "passou a RECEBER" : "AGORA NAO RECEBE MAIS";
            System.out.println(nome + " " + status + " notificacoes do genero " + genero);
        } else {
            System.out.println(nome + " nao esta inscrito no genero " + genero);
        }
    }
    
    public boolean isInscritoNoGenero(String genero) {
        return preferenciasNotificacao.containsKey(genero);
    }
    
    public boolean querReceberNotificacao(String genero) {
        return preferenciasNotificacao.getOrDefault(genero, false);
    }
    
    @Override
    public void update(String mensagem, String genero) {
        if (querReceberNotificacao(genero)) {
            System.out.println(nome + " recebeu: " + mensagem);
        } else {
            System.out.println(nome + " (inscrito, mas nao quer notificacoes de " + genero + ") ignorou: " + mensagem);
        }
    }
}