package com.example.proyectoandroid.db;

public class UsuarioContract {
    private UsuarioContract(){}

    public static class UsuarioEntry{
        public static final String TABLE_NAME = "Usuario";
        public static final String COLUMN_RUT = "RutUsuario";
        public static final String COLUMN_NAME = "Nombre";
        public static final String COLUMN_CORREO = "Correo";
        public static final String COLUMN_PASSWORD = "Contraseña";

    }
}
