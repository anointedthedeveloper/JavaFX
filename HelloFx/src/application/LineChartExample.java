
package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.stage.Stage;

public class LineChartExample extends Application {

    @Override
    public void start(Stage primaryStage) {
        NumberAxis xAxis = new NumberAxis(0, 3, 1);
        NumberAxis yAxis = new NumberAxis(0, 15, 5);

        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);

        XYChart.Series<Number, Number> series = new XYChart.Series<>();

        series.getData().addAll(new XYChart.Data<>(0, 0),
                                new XYChart.Data<>(1, 5),
                                new XYChart.Data<>(2, 10),
                                new XYChart.Data<>(3, 15));

        lineChart.getData().add(series);

        Scene scene = new Scene(lineChart, 400, 300);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Line Chart Example");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
