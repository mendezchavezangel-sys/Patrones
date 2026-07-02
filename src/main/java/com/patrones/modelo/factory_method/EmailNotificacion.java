package com.patrones.modelo.factory_method;

public class EmailNotificacion implements Notificacion {

    @Override
    public void enviar() {
        System.out.println("Enviando notificación por Email...");
    }

}
