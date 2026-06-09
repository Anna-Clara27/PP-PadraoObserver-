/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package subject;

/**
 *
 * @author Anna
 */
import observer.Observer;

public interface Subject {
    
    void registrarObserver(Observer observer);
    void removerObserver(Observer observer);
    void notificarObservers(String mensagem, String genero);
}