package com.patrones.modelo.factory_method;

public class EmailCreador extends Creador {

    @Override
    public Notificacion crearNotificacion() {
        return new EmailNotificacion();
    }

}
