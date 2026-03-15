package cl.untec.biblioteca.dao;

public class UsuarioDAO {

    public boolean validarUsuario(String usuario, String password) {

        if(usuario.equals("admin") && password.equals("1234")){
            return true;
        }

        return false;
    }

}