package snakegame;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class SnakeController {

    @FXML
    private TextField usernameField;

    private Stage mainStage;

    public void setMainStage(Stage stage) {
        this.mainStage = stage;
    }

    @FXML
    private void startGame() {
        try {
            String username = usernameField.getText().isEmpty() ? "user1" : usernameField.getText();

            SnakeGame game = new SnakeGame(); 
            game.setUsername(username);
            game.startGame(mainStage); 
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
