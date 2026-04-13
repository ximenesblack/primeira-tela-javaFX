package org.example.app_com_interface;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.io.IOException;

public class HelloController {
    @FXML
   TextField txtUsuario;
    @FXML
   PasswordField pswsenha;
    @FXML
    Button btnlogin;
    @FXML
    Label labellogin;

    @FXML
    protected void onButtonLoginClick(){
        //labellogin.setText("login realizado com sucesso,bem vindo");
        LoginDAO usuario = new LoginDAO();
        String Usuariodigitado = txtUsuario.getText();
        String Senhadigitado = pswsenha.getText();
        boolean autenticar = usuario.autenticar(Usuariodigitado,Senhadigitado);
        if (autenticar == true) {
            labellogin.setText("Usuario e senha corretos");
        }
        else {
            labellogin.setText("Usuario ou senha incorretos");
        }
    }
    @FXML
    protected void irParaTeladeCadastro() throws IOException {
        HelloApplication.trocadorDeTelas("cadastro.fxml");
    }
}
