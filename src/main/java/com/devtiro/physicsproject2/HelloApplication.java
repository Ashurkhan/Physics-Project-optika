package com.devtiro.physicsproject2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.Modality;


public class HelloApplication extends Application {
    private static final int WIDTH = 1000;
    private static final int HEIGHT = 600;
    private boolean isConvexLens1 = true; // Первая линза
    private boolean isConvexLens2 = true; // Вторая линза
    private double focalLength1 = 100;
    private double focalLength2 = 100;
    private double lensDistance = 100; // Расстояние между линзами
    private double objectDistance = 200;
    private double objectHeight = 50;
    private double scatteringFactor = 0.1; // Коэффициент рассеяния для размытия

    @Override
    public void start(Stage primaryStage) {
        Canvas canvas = new Canvas(WIDTH, HEIGHT);
        VBox root = new VBox(10);

        // Элементы управления
        Button toggleLens1Button = new Button("Сменить линзу 1 (текущая: собирающая)");
        Button toggleLens2Button = new Button("Сменить линзу 2 (текущая: собирающая)");
        Slider focalSlider1 = new Slider(50, 200, focalLength1);
        Slider focalSlider2 = new Slider(50, 200, focalLength2);
        Slider lensDistanceSlider = new Slider(50, 300, lensDistance);
        Slider objectDistanceSlider = new Slider(50, 400, objectDistance);
        Slider objectHeightSlider = new Slider(20, 100, objectHeight);
        Slider scatteringSlider = new Slider(0, 0.5, scatteringFactor);
        Button theoryButton = new Button("Показать теорию");

        Label focalLabel1 = new Label("Фокусное расстояние линзы 1: 100");
        Label focalLabel2 = new Label("Фокусное расстояние линзы 2: 100");
        Label lensDistanceLabel = new Label("Расстояние между линзами: 100");
        Label distanceLabel = new Label("Расстояние до объекта: 200");
        Label heightLabel = new Label("Высота объекта: 50");
        Label scatteringLabel = new Label("Коэффициент рассеяния: 0.1");

        // Обработчики
        toggleLens1Button.setOnAction(e -> {
            isConvexLens1 = !isConvexLens1;
            toggleLens1Button.setText("Сменить линзу 1 (текущая: " + (isConvexLens1 ? "собирающая" : "рассеивающая") + ")");
            drawSimulation(canvas.getGraphicsContext2D());
        });

        toggleLens2Button.setOnAction(e -> {
            isConvexLens2 = !isConvexLens2;
            toggleLens2Button.setText("Сменить линзу 2 (текущая: " + (isConvexLens2 ? "собирающая" : "рассеивающая") + ")");
            drawSimulation(canvas.getGraphicsContext2D());
        });

        focalSlider1.valueProperty().addListener((obs, old, newVal) -> {
            focalLength1 = newVal.doubleValue();
            focalLabel1.setText(String.format("Фокусное расстояние линзы 1: %.0f", focalLength1));
            drawSimulation(canvas.getGraphicsContext2D());
        });

        focalSlider2.valueProperty().addListener((obs, old, newVal) -> {
            focalLength2 = newVal.doubleValue();
            focalLabel2.setText(String.format("Фокусное расстояние линзы 2: %.0f", focalLength2));
            drawSimulation(canvas.getGraphicsContext2D());
        });

        lensDistanceSlider.valueProperty().addListener((obs, old, newVal) -> {
            lensDistance = newVal.doubleValue();
            lensDistanceLabel.setText(String.format("Расстояние между линзами: %.0f", lensDistance));
            drawSimulation(canvas.getGraphicsContext2D());
        });

        objectDistanceSlider.valueProperty().addListener((obs, old, newVal) -> {
            objectDistance = newVal.doubleValue();
            distanceLabel.setText(String.format("Расстояние до объекта: %.0f", objectDistance));
            drawSimulation(canvas.getGraphicsContext2D());
        });

        objectHeightSlider.valueProperty().addListener((obs, old, newVal) -> {
            objectHeight = newVal.doubleValue();
            heightLabel.setText(String.format("Высота объекта: %.0f", objectHeight));
            drawSimulation(canvas.getGraphicsContext2D());
        });

        scatteringSlider.valueProperty().addListener((obs, old, newVal) -> {
            scatteringFactor = newVal.doubleValue();
            scatteringLabel.setText(String.format("Коэффициент рассеяния: %.1f", scatteringFactor));
            drawSimulation(canvas.getGraphicsContext2D());
        });

        theoryButton.setOnAction(e -> showTheoryWindow());

        root.getChildren().addAll(canvas, toggleLens1Button, toggleLens2Button, focalLabel1, focalSlider1,
                focalLabel2, focalSlider2, lensDistanceLabel, lensDistanceSlider, distanceLabel, objectDistanceSlider,
                heightLabel, objectHeightSlider, scatteringLabel, scatteringSlider, theoryButton);

        Scene scene = new Scene(root, WIDTH, HEIGHT + 400);
        primaryStage.setTitle("Симулятор линз с двойным фокусированием");
        primaryStage.setScene(scene);
        primaryStage.show();

        drawSimulation(canvas.getGraphicsContext2D());
    }

    private void drawSimulation(GraphicsContext gc) {
        gc.clearRect(0, 0, WIDTH, HEIGHT);

        // Оптическая ось
        gc.setStroke(Color.BLACK);
        gc.strokeLine(0, HEIGHT/2, WIDTH, HEIGHT/2);

        // Линзы
        double lens1X = WIDTH/3;
        double lens2X = lens1X + lensDistance;
        gc.setStroke(Color.BLUE);
        gc.setLineWidth(3);
        // Первая линза
        gc.strokeLine(lens1X, HEIGHT/2 - 100, lens1X, HEIGHT/2 + 100);
        if (isConvexLens1) {
            gc.strokeLine(lens1X - 10, HEIGHT/2 - 100, lens1X + 10, HEIGHT/2 - 100);
            gc.strokeLine(lens1X - 10, HEIGHT/2 + 100, lens1X + 10, HEIGHT/2 + 100);
        } else {
            gc.strokeLine(lens1X - 10, HEIGHT/2 - 100, lens1X - 10, HEIGHT/2 + 100);
            gc.strokeLine(lens1X + 10, HEIGHT/2 - 100, lens1X + 10, HEIGHT/2 + 100);
        }
        // Вторая линза
        gc.strokeLine(lens2X, HEIGHT/2 - 100, lens2X, HEIGHT/2 + 100);
        if (isConvexLens2) {
            gc.strokeLine(lens2X - 10, HEIGHT/2 - 100, lens2X + 10, HEIGHT/2 - 100);
            gc.strokeLine(lens2X - 10, HEIGHT/2 + 100, lens2X + 10, HEIGHT/2 + 100);
        } else {
            gc.strokeLine(lens2X - 10, HEIGHT/2 - 100, lens2X - 10, HEIGHT/2 + 100);
            gc.strokeLine(lens2X + 10, HEIGHT/2 - 100, lens2X + 10, HEIGHT/2 + 100);
        }

        // Фокусы
        gc.setFill(Color.RED);
        double f1 = isConvexLens1 ? focalLength1 : -focalLength1;
        double f2 = isConvexLens2 ? focalLength2 : -focalLength2;
        gc.fillOval(lens1X + f1 - 5, HEIGHT/2 - 5, 10, 10);
        gc.fillOval(lens1X - f1 - 5, HEIGHT/2 - 5, 10, 10);
        gc.fillOval(lens2X + f2 - 5, HEIGHT/2 - 5, 10, 10);
        gc.fillOval(lens2X - f2 - 5, HEIGHT/2 - 5, 10, 10);

        // Объект (стрелка)
        double objectX = lens1X - objectDistance;
        gc.setStroke(Color.GREEN);
        gc.setLineWidth(2);
        gc.strokeLine(objectX, HEIGHT/2, objectX, HEIGHT/2 - objectHeight);
        gc.strokeLine(objectX - 5, HEIGHT/2 - objectHeight, objectX + 5, HEIGHT/2 - objectHeight);
        gc.strokeLine(objectX, HEIGHT/2 - objectHeight, objectX + 5, HEIGHT/2 - objectHeight + 5);
        gc.strokeLine(objectX, HEIGHT/2 - objectHeight, objectX - 5, HEIGHT/2 - objectHeight + 5);

        // Первая линза: промежуточное изображение
        double imageDistance1 = calculateImageDistance(isConvexLens1, focalLength1, objectDistance);
        double magnification1 = calculateMagnification(imageDistance1, objectDistance);
        double imageHeight1 = objectHeight * magnification1;
        double imageX1 = lens1X + imageDistance1;

        // Лучи для первой линзы
        gc.setStroke(Color.ORANGE);
        gc.setLineWidth(1);
        // Луч 1: параллельный
        gc.strokeLine(objectX, HEIGHT/2 - objectHeight, lens1X, HEIGHT/2 - objectHeight);
        if (isConvexLens1) {
            double angle = Math.atan2(imageHeight1, imageDistance1);
            gc.strokeLine(lens1X, HEIGHT/2 - objectHeight, lens1X + 200, HEIGHT/2 - objectHeight + 200 * Math.tan(angle));
        } else {
            double virtualFocalX = lens1X - focalLength1;
            double angle = Math.atan2(HEIGHT/2 - objectHeight, lens1X - virtualFocalX);
            gc.strokeLine(lens1X, HEIGHT/2 - objectHeight, lens1X - 200, HEIGHT/2 - objectHeight - 200 * Math.tan(angle));
        }
        // Луч 2: через центр
        gc.strokeLine(objectX, HEIGHT/2 - objectHeight, lens1X, HEIGHT/2);
        gc.strokeLine(lens1X, HEIGHT/2, lens1X + 200, HEIGHT/2 + (HEIGHT/2 - objectHeight));

        // Промежуточное изображение
        gc.setStroke(Color.PURPLE);
        gc.strokeLine(imageX1, HEIGHT/2, imageX1, HEIGHT/2 - imageHeight1);
        gc.strokeLine(imageX1 - 5, HEIGHT/2 - imageHeight1, imageX1 + 5, HEIGHT/2 - imageHeight1);
        gc.strokeLine(imageX1, HEIGHT/2 - imageHeight1, imageX1 + 5, HEIGHT/2 - imageHeight1 + 5);
        gc.strokeLine(imageX1, HEIGHT/2 - imageHeight1, imageX1 - 5, HEIGHT/2 - imageHeight1 + 5);

        // Вторая линза: окончательное изображение
        double objectDistance2 = Math.abs(imageX1 - lens2X); // Расстояние от промежуточного изображения до второй линзы
        double imageDistance2 = calculateImageDistance(isConvexLens2, focalLength2, objectDistance2);
        double magnification2 = calculateMagnification(imageDistance2, objectDistance2);
        double imageHeight2 = imageHeight1 * magnification2;
        double imageX2 = lens2X + imageDistance2;

        // Лучи для второй линзы
        gc.setStroke(Color.ORANGE);
        // Луч 1: параллельный
        gc.strokeLine(imageX1, HEIGHT/2 - imageHeight1, lens2X, HEIGHT/2 - imageHeight1);
        if (isConvexLens2) {
            double angle = Math.atan2(imageHeight2, imageDistance2);
            gc.strokeLine(lens2X, HEIGHT/2 - imageHeight1, lens2X + 200, HEIGHT/2 - imageHeight1 + 200 * Math.tan(angle));
        } else {
            double virtualFocalX = lens2X - focalLength2;
            double angle = Math.atan2(HEIGHT/2 - imageHeight1, lens2X - virtualFocalX);
            gc.strokeLine(lens2X, HEIGHT/2 - imageHeight1, lens2X - 200, HEIGHT/2 - imageHeight1 - 200 * Math.tan(angle));
            // Рассеяние: добавляем размытие
            gc.setStroke(Color.ORANGE.deriveColor(0, 1, 1, 0.5));
            for (int i = 0; i < 5; i++) {
                double scatterAngle = angle + scatteringFactor * (Math.random() - 0.5);
                gc.strokeLine(lens2X, HEIGHT/2 - imageHeight1, lens2X - 200, HEIGHT/2 - imageHeight1 - 200 * Math.tan(scatterAngle));
            }
        }
        // Луч 2: через центр
        gc.setStroke(Color.ORANGE);
        gc.strokeLine(imageX1, HEIGHT/2 - imageHeight1, lens2X, HEIGHT/2);
        gc.strokeLine(lens2X, HEIGHT/2, lens2X + 200, HEIGHT/2 + (HEIGHT/2 - imageHeight1));

        // Окончательное изображение с рассеянием
        gc.setStroke(Color.PURPLE);
        gc.setLineWidth(2);
        if (isConvexLens2) {
            gc.strokeLine(imageX2, HEIGHT/2, imageX2, HEIGHT/2 - imageHeight2);
            gc.strokeLine(imageX2 - 5, HEIGHT/2 - imageHeight2, imageX2 + 5, HEIGHT/2 - imageHeight2);
            gc.strokeLine(imageX2, HEIGHT/2 - imageHeight2, imageX2 + 5, HEIGHT/2 - imageHeight2 + 5);
            gc.strokeLine(imageX2, HEIGHT/2 - imageHeight2, imageX2 - 5, HEIGHT/2 - imageHeight2 + 5);
        } else {
            // Размытое изображение
            gc.setStroke(Color.PURPLE.deriveColor(0, 1, 1, 0.5));
            for (int i = 0; i < 5; i++) {
                double scatterX = imageX2 + scatteringFactor * 50 * (Math.random() - 0.5);
                double scatterHeight = imageHeight2 + scatteringFactor * 50 * (Math.random() - 0.5);
                gc.strokeLine(scatterX, HEIGHT/2, scatterX, HEIGHT/2 - scatterHeight);
                gc.strokeLine(scatterX - 5, HEIGHT/2 - scatterHeight, scatterX + 5, HEIGHT/2 - scatterHeight);
                gc.strokeLine(scatterX, HEIGHT/2 - scatterHeight, scatterX + 5, HEIGHT/2 - scatterHeight + 5);
                gc.strokeLine(scatterX, HEIGHT/2 - scatterHeight, scatterX - 5, HEIGHT/2 - scatterHeight + 5);
            }
        }
    }

    private double calculateImageDistance(boolean isConvex, double focalLength, double objectDistance) {
        double f = isConvex ? focalLength : -focalLength;
        return 1 / ((1 / f) - (1 / objectDistance));
    }

    private double calculateMagnification(double imageDistance, double objectDistance) {
        return -imageDistance / objectDistance;
    }

    private void showTheoryWindow() {
        Stage theoryStage = new Stage();
        theoryStage.initModality(Modality.APPLICATION_MODAL);
        theoryStage.setTitle("Теория линз");

        TextArea theoryText = new TextArea();
        theoryText.setEditable(false);
        theoryText.setText(
                "ТЕОРИЯ: ОПТИКА ЛИНЗ\n\n" +
                        "1. Формула тонкой линзы:\n" +
                        "   1/f = 1/d + 1/i\n" +
                        "   где f — фокусное расстояние (положительное для собирающей линзы, отрицательное для рассеивающей),\n" +
                        "   d — расстояние до объекта, i — расстояние до изображения.\n\n" +
                        "2. Увеличение:\n" +
                        "   M = -i/d\n" +
                        "   где M — линейное увеличение (положительное для прямого изображения, отрицательное для перевёрнутого).\n\n" +
                        "3. Оптическая сила:\n" +
                        "   D = 1/f\n" +
                        "   где D — оптическая сила (в диоптриях), f — в метрах.\n\n" +
                        "4. Комбинация двух линз:\n" +
                        "   Общая оптическая сила: D_total = D_1 + D_2 - L * D_1 * D_2\n" +
                        "   где D_1 = 1/f_1, D_2 = 1/f_2, L — расстояние между линзами.\n" +
                        "   Эквивалентное фокусное расстояние: f_total = 1/D_total.\n" +
                        "   Промежуточное изображение от первой линзы становится объектом для второй:\n" +
                        "   d_2 = |i_1 - L|.\n\n" +
                        "5. Рассеяние света:\n" +
                        "   Рассеивающая линза создаёт виртуальное изображение, которое может быть размытым из-за диффузии.\n" +
                        "   В симуляторе это моделируется случайными отклонениями лучей и изображения, пропорциональными коэффициенту рассеяния.\n\n" +
                        "Применение в симуляторе:\n" +
                        "- Лучи для собирающей линзы: параллельный луч проходит через фокус, луч через центр идёт прямо.\n" +
                        "- Лучи для рассеивающей линзы: параллельный луч расходится, продолжение идёт от виртуального фокуса.\n" +
                        "- Двойное фокусирование: первая линза формирует промежуточное изображение, вторая изменяет его."
        );

        VBox theoryRoot = new VBox(10, theoryText);
        Scene theoryScene = new Scene(theoryRoot, 200, 100);
        theoryStage.setScene(theoryScene);
        theoryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}