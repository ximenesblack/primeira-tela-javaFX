package org.example.app_com_interface;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.mindrot.jbcrypt.BCrypt;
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
        CadastroDAO usuario = new CadastroDAO();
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
            return;
        }

        if (!(senhaD.equals(confirmarD))) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("senhas não conferem");
            alerta.setHeaderText(null);
            alerta.setContentText("as senhas não batem digite a senha e o confirmar senha iguais ");
            alerta.showAndWait();

            return;
        }
        String senhaHash = BCrypt.hashpw(senhaD, BCrypt.gensalt(12)); // 12 = custo
        System.out.println("Hash gerado: " + senhaHash);
        usuario.criar(nomeD,emailD,senhaHash);
    }
    @FXML private TextField estiloField;

    @FXML
    protected void onvoltarclick() throws IOException {
        HelloApplication.trocadorDeTelas("hello-view.fxml");
    }
}