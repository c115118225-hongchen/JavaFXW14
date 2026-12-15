package com.mycompany.mavenproject3;

import javafx.application.Application;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. 建立輸入框與提示文字
        TextField tfChinese = new TextField();
        tfChinese.setPromptText("國文分數");
        
        TextField tfEnglish = new TextField();
        tfEnglish.setPromptText("英文分數");
        
        TextField tfMath = new TextField();
        tfMath.setPromptText("數學分數");

        // 2. 建立按鈕與結果顯示標籤
        Button btnCalc = new Button("計算");
        Label lblResult = new Label("請輸入分數後點擊計算");
        lblResult.setId("result-label");

        // 建立外部 Score 類別的計算物件
        Score score = new Score();

        // 3. 按鈕點擊事件：呼叫 Score 類別計算，並用 try-catch 防止輸入錯誤當機
        btnCalc.setOnAction(e -> {
            try {
                int c = Integer.parseInt(tfChinese.getText().trim());
                int eng = Integer.parseInt(tfEnglish.getText().trim());
                int m = Integer.parseInt(tfMath.getText().trim());

                score.setScores(c, eng, m);
                double avg = score.getAverage();
                String grade = score.getGrade();

                lblResult.setText(String.format("平均 %.1f，等第 %s", avg, grade));
            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入數字！");
            }
        });

        // 4. 使用 GridPane 進行網格排版
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(12);
        grid.setVgap(15);
        grid.setPadding(new Insets(25));

        grid.add(new Label("國文："), 0, 0);
        grid.add(tfChinese, 1, 0);

        grid.add(new Label("英文："), 0, 1);
        grid.add(tfEnglish, 1, 1);

        grid.add(new Label("數學："), 0, 2);
        grid.add(tfMath, 1, 2);

        grid.add(btnCalc, 0, 3, 2, 1);
        GridPane.setHalignment(btnCalc, HPos.CENTER);

        grid.add(lblResult, 0, 4, 2, 1);
        GridPane.setHalignment(lblResult, HPos.CENTER);

        // 5. 建立 Scene 並載入外部 style.css
        Scene scene = new Scene(grid, 360, 340);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());

        primaryStage.setTitle("成績等第計算器");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
