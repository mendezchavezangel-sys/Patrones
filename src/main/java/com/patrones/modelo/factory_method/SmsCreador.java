package com.patrones.modelo.factory_method;

public class SmsCreador extends Creador {

    @Override
    public Notificacion crearNotificacion() {
        return new SmsNotificacion();
    }

}