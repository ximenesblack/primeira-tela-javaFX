package org.example.app_com_interface;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;


public class CadastroController {
    @FXML
    TextField txtnome;
    @FXML
    TextField txtemail;
    @FXML
    PasswordField pswsenha;
    @FXML
    PasswordField pswconfirme;
    @FXML
    Button btnvoltar;
    @FXML
    Button btncadastrar;

    @FXML
    protected void clickcadastro(){
        LoginDAO usuario = new LoginDAO();
        String nomeD = txtnome.getText();
        String emailD = txtemail.getText();
        String senhaD = pswsenha.getText();
        String confirmarD = pswconfirme.getText();

        if (nomeD.isBlank()||senhaD.isBlank()||emailD.isBlank()||confirmarD.isBlank()) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("campos obrigatorios");
            alerta.setHeaderText(null);
            alerta.setContentText("preencha os campos");
            alerta.showAndWait();
        }

        if (senhaD.equals(confirmarD)) {
            usuario.criar(nomeD,emailD,senhaD);
        }
        else {
            IO.println("as senhas não conferem");
        }
    }
    @FXML private TextField estiloField;

    @FXML
    protected void onvoltarclick() throws IOException {
        HelloApplication.trocadorDeTelas("hello-view.fxml");
    }
}