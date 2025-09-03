package snakegame;

import java.io.IOException;
import java.util.LinkedList;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SnakeGame extends Application {

    private int direction = 1;
    private int speed = 20;
    private int width;
    private int height;
    private int size = 400;
    private int score = 0;
    private LinkedList<Rectangle> snakeBody = new LinkedList<>();
    private Rectangle food;
    private Group gameRoot;
    private Color bodyColor = Color.LIGHTGREEN;
    private fillagring lagring = new fillagring();
    private String username; 

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/snakeproject/snakeapp.fxml"));
        Pane root = loader.load();

        SnakeController controller = loader.getController();
        controller.setMainStage(stage); 

        Scene scene = new Scene(root);
        stage.setTitle("Snake Menu");
        stage.setScene(scene);
        stage.show();
    }

    public void startGame(Stage stage) {
        gameRoot = new Group();
        setSize(size);
        Rectangle background = new Rectangle(0, 0, width, height);
        background.setFill(Color.BLACK);

        Rectangle head = new Rectangle(20, 20);
        head.setFill(Color.GREEN);
        head.setTranslateX(width / 2);
        head.setTranslateY(height / 2);
        snakeBody.clear();
        snakeBody.add(head);

        gameRoot.getChildren().add(background);
        gameRoot.getChildren().addAll(snakeBody);
        spawnFood();

        Timeline timeline = new Timeline(
            new KeyFrame(Duration.millis(150), e -> {
                moveSnake();
                checkFoodCollision();
                checkGameOver();
            })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        Scene gameScene = new Scene(gameRoot, width, height);
        gameScene.setOnKeyPressed(this::handleKeyPress);

        stage.setTitle("Snake Game");
        stage.setScene(gameScene);
        stage.show();
    }

    public void moveSnake() {
        double prevX = snakeBody.getFirst().getTranslateX();
        double prevY = snakeBody.getFirst().getTranslateY();

        for (int i = snakeBody.size() - 1; i > 0; i--) {
            snakeBody.get(i).setTranslateX(snakeBody.get(i - 1).getTranslateX());
            snakeBody.get(i).setTranslateY(snakeBody.get(i - 1).getTranslateY());
        }

        if (direction == 1) snakeBody.getFirst().setTranslateX(prevX + speed);
        else if (direction == -1) snakeBody.getFirst().setTranslateX(prevX - speed);
        else if (direction == 2) snakeBody.getFirst().setTranslateY(prevY + speed);
        else if (direction == -2) snakeBody.getFirst().setTranslateY(prevY - speed);
    }

    private void checkFoodCollision() {
        Rectangle head = snakeBody.getFirst();
        for (int i = 1; i < snakeBody.size(); i++){
            if (snakeBody.get(i).getTranslateX() == food.getTranslateX() && snakeBody.get(i).getTranslateY() == food.getTranslateY()){
                gameRoot.getChildren().remove(food);
                spawnFood();
            }
        }
        if (head.getTranslateX() == food.getTranslateX() && head.getTranslateY() == food.getTranslateY()) {
            score++;
            newBodyPart();
            spawnFood();

        }
    }

    public void newBodyPart() {
        Rectangle newSegment = new Rectangle(20, 20);
        newSegment.setFill(bodyColor);
        snakeBody.add(newSegment);
        newSegment.setTranslateX(10000); ///gjør opp for lite øyeblikk
        gameRoot.getChildren().add(newSegment);
        newSegment.setTranslateX(snakeBody.getLast().getTranslateX());
        newSegment.setTranslateY(snakeBody.getLast().getTranslateY());
    }

    public void spawnFood() {
        if (food != null) {
            gameRoot.getChildren().remove(food);
        }
        int randomX = ((int) (Math.random() * (width / 20)) * 20);
        int randomY = ((int) (Math.random() * (height / 20)) * 20);
        food = new Rectangle(20, 20);
        food.setFill(Color.RED);
        food.setTranslateX(randomX);
        food.setTranslateY(randomY);
        gameRoot.getChildren().add(food);
    }

    private void checkGameOver() {
        Rectangle head = snakeBody.getFirst();
        double x = head.getTranslateX();
        double y = head.getTranslateY();

        if (x < 0 || x >= width || y < 0 || y >= height) {
            System.out.println("GAME OVER! Score: " + score);
            lagring.saveGame(score, username);
            System.exit(0);
        }

        if (score == size-1){
            System.out.println("Congratulations! Score: " + score);
            lagring.saveGame(score, username);
            System.exit(0);
        }

        for (int i = 1; i < snakeBody.size(); i++) {
            if (x == snakeBody.get(i).getTranslateX() && y == snakeBody.get(i).getTranslateY()) {
                System.out.println("GAME OVER! Score: " + score);
                lagring.saveGame(score, username);
                System.exit(0);
            }
        }
    }

    public void handleKeyPress(KeyEvent event) {
        if (event.getCode() == KeyCode.LEFT && direction != 1) direction = -1;
        else if (event.getCode() == KeyCode.RIGHT && direction != -1) direction = 1;
        else if (event.getCode() == KeyCode.UP && direction != 2) direction = -2;
        else if (event.getCode() == KeyCode.DOWN && direction != -2) direction = 2;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public static void main(String[] args) {
        launch(args);
    }

    public Rectangle getFood() {
        return food;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setSize(int size) {
        this.size = size;
        this.width = size;
        this.height = size;
    }
    
}

