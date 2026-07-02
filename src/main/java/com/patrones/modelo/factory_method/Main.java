package com.patrones.modelo.factory_method;

public class Main {

    public static void main(String[] args) {

        Creador creador;

        creador = new EmailCreador();

        Notificacion notificacion = creador.crearNotificacion();

        notificacion.enviar();

        System.out.println();

        creador = new SmsCreador();

        notificacion = creador.crearNotificacion();

        notificacion.enviar();

    }

}
