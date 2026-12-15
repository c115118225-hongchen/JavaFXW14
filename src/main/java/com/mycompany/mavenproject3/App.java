package com.mycompany.mavenproject3;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {

        TextField tfChinese = new TextField();
        tfChinese.setPromptText("國文分數");
        
        TextField tfEnglish = new TextField();
        tfEnglish.setPromptText("英文分數");
        
        TextField tfMath = new TextField();
        tfMath.setPromptText("數學分數");

        Button btnCalc = new Button("計算");

        Label lblResult = new Label("請輸入分數後點擊計算");
        lblResult.setId("result-label");

        Score score = new Score();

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
                lblResult.setText("錯誤：請輸入有效的整數分數！");
            }
        });

        HBox row1 = new HBox(10, new Label("國文:"), tfChinese);
        row1.setAlignment(Pos.CENTER);

        HBox row2 = new HBox(10, new Label("英文:"), tfEnglish);
        row2.setAlignment(Pos.CENTER);

        HBox row3 = new HBox(10, new Label("數學:"), tfMath);
        row3.setAlignment(Pos.CENTER);

        VBox root = new VBox(15, row1, row2, row3, btnCalc, lblResult);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 360, 330);
        scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        primaryStage.setTitle("成績等第計算器");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

class Score {
    private int chinese;
    private int english;
    private int math;

    public void setScores(int a, int b, int c) {
        this.chinese = a;
        this.english = b;
        this.math = c;
    }

    public double getAverage() {
        return (chinese + english + math) / 3.0;
    }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) {
            return "A";
        } else if (avg >= 80) {
            return "B";
        } else if (avg >= 70) {
            return "C";
        } else if (avg >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}
