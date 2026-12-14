import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class App extends Application {

    // Your existing classes
    datasetManager manager = new datasetManager();
    randomForest forest = new randomForest();
    patientDataCompare comparator = new patientDataCompare();

    // Input fields
    TextField ageField = new TextField();
    TextField bmiField = new TextField();
    TextField hba1cField = new TextField();
    TextField glucoseField = new TextField();

    ComboBox<String> hypertensionBox = new ComboBox<>();
    ComboBox<String> heartDiseaseBox = new ComboBox<>();
    ComboBox<String> smokingBox = new ComboBox<>();

    Label predictionLabel = new Label("Prediction: Waiting...");
    Label comparisonLabel = new Label("Comparison: Waiting...");
    Label overallSimilarityLabel =
    new Label("Overall Similarity: Waiting...");

    Label ageComparisonLabel = new Label();
    Label bmiComparisonLabel = new Label();
    Label hba1cComparisonLabel = new Label();
    Label glucoseComparisonLabel = new Label();
    Label comorbidityComparisonLabel = new Label();

    boolean forestBuilt = false;

    @Override
    public void start(Stage stage) {

        // Input choices
        hypertensionBox.getItems().addAll("0", "1");
        heartDiseaseBox.getItems().addAll("0", "1");

        smokingBox.getItems().addAll(
            "Never",
            "No Info",
            "Current",
            "Former",
            "Ever",
            "Not Current"
        );

        // Layout
        GridPane inputs = new GridPane();
        inputs.setHgap(12);
        inputs.setVgap(12);

        inputs.add(new Label("Age:"), 0, 0);
        inputs.add(ageField, 1, 0);

        inputs.add(new Label("Hypertension:"), 0, 1);
        inputs.add(hypertensionBox, 1, 1);

        inputs.add(new Label("Heart Disease:"), 0, 2);
        inputs.add(heartDiseaseBox, 1, 2);

        inputs.add(new Label("Smoking History:"), 0, 3);
        inputs.add(smokingBox, 1, 3);

        inputs.add(new Label("BMI:"), 0, 4);
        inputs.add(bmiField, 1, 4);

        inputs.add(new Label("HbA1c Level:"), 0, 5);
        inputs.add(hba1cField, 1, 5);

        inputs.add(new Label("Blood Glucose:"), 0, 6);
        inputs.add(glucoseField, 1, 6);

        Button launchButton = new Button("Launch");
        launchButton.setOnAction(event -> launchPrediction());

        VBox layout = new VBox(
        18,
        new Label("Patient Prediction System"),
        inputs,
        launchButton,
        predictionLabel,
        new Label("Patient Comparison"),
        overallSimilarityLabel,
        ageComparisonLabel,
        bmiComparisonLabel,
        hba1cComparisonLabel,
        glucoseComparisonLabel,
        comorbidityComparisonLabel
        );

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(25));

        layout.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #3984D6;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 8;"
        );

        Scene scene = new Scene(layout, 550, 600);

        stage.setTitle("Patient Prediction System");
        stage.setScene(scene);
        stage.show();
    }

    private void launchPrediction() {

    try {
        // 1. Create patient from user input
        patientData patient = new patientData();

        patient.setAge(Double.parseDouble(ageField.getText()));
        patient.setHypertension(
            Integer.parseInt(hypertensionBox.getValue())
        );
        patient.setHeartDisease(
            Integer.parseInt(heartDiseaseBox.getValue())
        );
        patient.setSmokingHostory(smokingBox.getValue());
        patient.setBMI(Double.parseDouble(bmiField.getText()));
        patient.setHbA1cLevel(
            Double.parseDouble(hba1cField.getText())
        );
        patient.setBloodGlucose(
            Integer.parseInt(glucoseField.getText())
        );

        // Diabetes is the value being predicted.
        patient.setDiabetes(-1);

        // 2. Clean patient information
        patient = patient.clean(patient);

        // 3. Load and clean dataset once
        if (!forestBuilt) {

            manager.setDataset();
            manager.cleanDataset();

            // 4. Build the 100-tree forest
            for (int i = 0; i < 100; i++) {

                patientData[] data = manager.bootstrap();

                tree temp = new tree(data);
                temp.split();

                forest.setTrees(temp, i);
            }

            // Prepare healthy comparison data
            comparator.requestHealthyData(manager);

            forestBuilt = true;
        }

        // 5. Make prediction
        forest.setPredictData(patient);

        int prediction = forest.makePrediction(0);

        // 6. Display prediction
        if (prediction == 1) {
            predictionLabel.setText(
                "Prediction: Diabetes class (1)"
            );
        }
        else {
            predictionLabel.setText(
                "Prediction: Non-diabetes class (0)"
            );
        }

        // Compare patient against healthy dataset records
double overallSimilarity = comparator.compareData(patient);

// Retrieve individual comparison results
double[] similarity = comparator.getSimilarity();
double[] difference = comparator.getDifference();

// Display overall similarity
overallSimilarityLabel.setText(
    String.format("Overall Similarity: %.2f%%",
    overallSimilarity * 100)
);

// Display individual comparisons
ageComparisonLabel.setText(
    String.format("Age: Difference %.2f | Similarity %.2f%%",
    difference[0], similarity[0] * 100)
);

bmiComparisonLabel.setText(
    String.format("BMI: Difference %.2f | Similarity %.2f%%",
    difference[1], similarity[1] * 100)
);

hba1cComparisonLabel.setText(
    String.format("HbA1c: Difference %.2f | Similarity %.2f%%",
    difference[2], similarity[2] * 100)
);

glucoseComparisonLabel.setText(
    String.format("Blood Glucose: Difference %.2f | Similarity %.2f%%",
    difference[3], similarity[3] * 100)
);

comorbidityComparisonLabel.setText(
    String.format("Comorbidities: Difference %.2f | Similarity %.2f%%",
    difference[4], similarity[4] * 100)
);

    }
    catch (Exception e) {
        new Alert(
            Alert.AlertType.ERROR,
            "Please check your inputs.\n" + e.getMessage()
        ).showAndWait();
    }
    }

    public static void main(String[] args) {
        launch(args);
    }
}