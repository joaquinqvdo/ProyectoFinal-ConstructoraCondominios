package gestion;

import clases.Usuario;

public class GestionUsuario {
    private GestionSistema gestionSistema;

    public GestionUsuario(GestionSistema gestionSistema) {
        this.gestionSistema = gestionSistema;
    }

    public Usuario validarLogin(String usuario, String clave) {
        return gestionSistema.validarLogin(usuario, clave);
    }
}
