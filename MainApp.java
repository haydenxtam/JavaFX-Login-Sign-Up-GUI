package com.example.assignment5;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class MainApp extends Application {
    private final File userFile = new File("user.txt");
    private int attempts = 0;
    private final int MAX_ATTEMPTS = 5;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Tam, Hayden : 219657378");
        Button signUpButton = new Button("Sign Up");
        Button signInButton = new Button("Sign In");

        signUpButton.setOnAction(e -> showSignUpScene(primaryStage));
        signInButton.setOnAction(e -> showSignInScene(primaryStage));

        Image logoImage = new Image(getClass().getResource("/logo.png").toExternalForm());
        ImageView logoView = new ImageView(logoImage);
        logoView.setFitWidth(250);
        logoView.setPreserveRatio(true);
        VBox.setMargin(logoView, new Insets(0, 0, 20, 0));

        VBox layout = new VBox(10, logoView, signUpButton, signInButton);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);
        layout.setBackground(new Background(
                new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)
        ));

        Scene scene = new Scene(layout, 500, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showSignUpScene(Stage stage) {
        Label userLabel = new Label("Username:");
        userLabel.setStyle("-fx-text-fill: white");
        TextField userField = new TextField();

        Label passLabel = new Label("Password:");
        passLabel.setStyle("-fx-text-fill: white");
        PasswordField passField = new PasswordField();

        Label message = new Label();
        Button submit = new Button("Register");

        submit.setOnAction(e -> {
            Map<String, String> users = loadUsers();
            String user = userField.getText().trim();
            String pass = passField.getText().trim();

            if (users.containsKey(user)) {
                message.setText("Username already exists. Try again.");
                message.setStyle("-fx-text-fill: white;");
            } else {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(userFile, true))) {
                    writer.write(user + "," + pass);
                    writer.newLine();
                    message.setText("User registered successfully.");
                    message.setStyle("-fx-text-fill: white;");
                } catch (IOException ex) {
                    message.setText("Error writing to file.");
                    message.setStyle("-fx-text-fill: white;");
                }
            }
        });

        Image logoImage = new Image(getClass().getResource("/logo.png").toExternalForm());
        ImageView logoView = new ImageView(logoImage);
        logoView.setFitWidth(250);
        logoView.setPreserveRatio(true);
        VBox.setMargin(logoView, new Insets(0, 0, 20, 0));

        VBox layout = new VBox(10, logoView, userLabel, userField, passLabel, passField, submit, message);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);
        layout.setBackground(new Background(
                new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)
        ));

        stage.setScene(new Scene(layout, 500, 400));
    }

    private void showSignInScene(Stage stage) {
        Label userLabel = new Label("Username:");
        userLabel.setStyle("-fx-text-fill: white");
        TextField userField = new TextField();

        Label passLabel = new Label("Password:");
        passLabel.setStyle("-fx-text-fill: white");
        PasswordField passField = new PasswordField();

        Label message = new Label();
        Button login = new Button("Login");

        login.setOnAction(e -> {
            Map<String, String> users = loadUsers();
            String user = userField.getText().trim();
            String pass = passField.getText().trim();

            if (users.containsKey(user) && users.get(user).equals(pass)) {
                message.setText("Login successful!");
                message.setStyle("-fx-text-fill: white;");
                attempts = 0;
            } else {
                attempts++;
                if (attempts >= MAX_ATTEMPTS) {
                    stage.close();
                } else {
                    message.setText("Incorrect credentials. Attempts left: " + (MAX_ATTEMPTS - attempts));
                    message.setStyle("-fx-text-fill: white;");
                }
            }
        });

        Image logoImage = new Image(getClass().getResource("/logo.png").toExternalForm());
        ImageView logoView = new ImageView(logoImage);
        logoView.setFitWidth(250);
        logoView.setPreserveRatio(true);
        VBox.setMargin(logoView, new Insets(0, 0, 20, 0));

        VBox layout = new VBox(10, logoView, userLabel, userField, passLabel, passField, login, message);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);
        layout.setBackground(new Background(
                new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)
        ));

        stage.setScene(new Scene(layout, 500, 400));
    }

    private Map<String, String> loadUsers() {
        Map<String, String> users = new HashMap<>();
        if (userFile.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(userFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length == 2) {
                        users.put(parts[0], parts[1]);
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading user file.");
            }
        }
        return users;
    }

    public static void main (String[] args) {
        launch(args);
    }
}