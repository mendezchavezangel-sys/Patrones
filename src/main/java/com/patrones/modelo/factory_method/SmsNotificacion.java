package com.patrones.modelo.factory_method;

public class SmsNotificacion implements Notificacion {

    @Override
    public void enviar() {
        System.out.println("Enviando notificación por SMS...");
    }

}