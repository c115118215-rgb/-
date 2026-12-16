package mis.mavenproject1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class App extends Application {

    private final Temperature temperature = new Temperature();

    @Override
    public void start(Stage primaryStage) {
        Label lblTitle = new Label("溫度換算小工具");
        lblTitle.getStyleClass().add("title-label");

        Label lblInput = new Label("攝氏溫度 (°C)：");
        TextField txtCelsius = new TextField();
        txtCelsius.setPromptText("請輸入數字，例如 25");

        Button btnConvert = new Button("換算");
        Label lblResult = new Label("等待輸入...");
        lblResult.getStyleClass().add("result-label");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setPadding(new Insets(24));

        grid.add(lblTitle, 0, 0, 2, 1);
        grid.add(lblInput, 0, 1);
        grid.add(txtCelsius, 1, 1);
        grid.add(btnConvert, 0, 2, 2, 1);
        grid.add(lblResult, 0, 3, 2, 1);

        btnConvert.setOnAction(e -> {
            String rawText = txtCelsius.getText().trim();
            try {
                double c = Double.parseDouble(rawText);
                temperature.setCelsius(c);
                double f = temperature.toFahrenheit();
                String advice = temperature.suggest();
                lblResult.setText(f + " °F，" + advice);
            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入數字！");
            }
        });

        Scene scene = new Scene(grid, 360, 240);

        // 若有 style.css 放在 src/main/resources/style.css，會自動載入
        var cssUrl = getClass().getResource("/style.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        primaryStage.setTitle("溫度換算");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}