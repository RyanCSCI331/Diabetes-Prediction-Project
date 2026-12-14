public class Tests {
    public static void main(String[] args) {
        patientData[] temp = new patientData[6];
    //Unalances Testing split()
    String[][] rows = {
        {"Female", "53", "0", "0", "former", "27.32", "7", "159", "1"},
        {"Female", "67", "0", "0", "never", "63.48", "8.8", "155", "1"},
        {"Female", "36", "0", "0", "current", "32.27", "6.2", "220", "1"},
        {"Male", "5", "0", "0", "No info", "18.8", "6.2", "85", "0"},
        {"Male", "34", "0", "0", "never", "31.16", "5.8", "90", "0"},
        {"Female", "53", "0", "0", "former", "27.32", "7", "159", "1"}
    };

    for(int i = 0; i < rows.length; i++){
        patientData p = new patientData();

        p.setAge(Double.parseDouble(rows[i][1]));
        p.setHypertension(Integer.parseInt(rows[i][2]));
        p.setHeartDisease(Integer.parseInt(rows[i][3]));
        p.setSmokingHostory(rows[i][4]);
        p.setBMI(Double.parseDouble(rows[i][5]));
        p.setHbA1cLevel(Double.parseDouble(rows[i][6]));
        p.setBloodGlucose(Integer.parseInt(rows[i][7]));
        p.setDiabetes(Integer.parseInt(rows[i][8]));

        temp[i] = p;
    }
        tree testTree = new tree(temp);
        testTree.split();
        System.out.println(testTree);
//Balances Testing split()
        temp = new patientData[5];

        String[][] rows2 = {
            {"Female", "80", "0", "1", "never", "25.19", "6.6", "140", "0"},
            {"Female", "54", "0", "0", "No info", "27.32", "6.6", "80", "0"},
            {"Male", "28", "0", "0", "never", "27.32", "5.7", "158", "0"},
            {"Male", "73", "0", "0", "former", "25.91", "9", "160", "1"},
            {"Female", "53", "0", "0", "former", "27.32", "7", "159", "1"}
        };

        for(int i = 0; i < rows2.length; i++){
            patientData p = new patientData();

            p.setAge(Double.parseDouble(rows2[i][1]));
            p.setHypertension(Integer.parseInt(rows2[i][2]));
            p.setHeartDisease(Integer.parseInt(rows2[i][3]));
            p.setSmokingHostory(rows2[i][4]);
            p.setBMI(Double.parseDouble(rows2[i][5]));
            p.setHbA1cLevel(Double.parseDouble(rows2[i][6]));
            p.setBloodGlucose(Integer.parseInt(rows2[i][7]));
            p.setDiabetes(Integer.parseInt(rows2[i][8]));

            temp[i] = p;
        }
        testTree = new tree(temp);
        testTree.split();
        System.out.println(testTree);

//Stop | Testing stopCond() AND Pure purity | Testing Purity
        temp = new patientData[4];

String[][] rows3 = {
    {"Female", "44", "0", "0", "never", "19.31", "6.5", "200", "1"},
    {"Male", "67", "0", "1", "Not current", "27.32", "6.5", "200", "1"},
    {"Male", "50", "1", "0", "current", "27.32", "5.7", "260", "1"},
    {"Male", "73", "0", "0", "former", "25.91", "9", "160", "1"}
};

for(int i = 0; i < rows3.length; i++){
    patientData p = new patientData();

    p.setAge(Double.parseDouble(rows3[i][1]));
    p.setHypertension(Integer.parseInt(rows3[i][2]));
    p.setHeartDisease(Integer.parseInt(rows3[i][3]));
    p.setSmokingHostory(rows3[i][4]);
    p.setBMI(Double.parseDouble(rows3[i][5]));
    p.setHbA1cLevel(Double.parseDouble(rows3[i][6]));
    p.setBloodGlucose(Integer.parseInt(rows3[i][7]));
    p.setDiabetes(Integer.parseInt(rows3[i][8]));

    temp[i] = p;
}

// Put the data into a Node.
Node testNode = new Node();
testNode.setData(temp);
testTree.stopCond(testNode);
System.out.println("stopCond: " + testTree.stopCond(testNode));
System.out.println("Purity: " + testTree.purity(testNode));

//Continue | Testing stopCond() AND mixed purity | Testing purity()
temp = new patientData[5];

String[][] data4 = {
    {"Female", "53", "0", "0", "former", "27.32", "7", "159", "1"},
    {"Female", "67", "0", "0", "never", "63.48", "8.8", "155", "1"},
    {"Female", "36", "0", "0", "current", "32.27", "6.2", "220", "1"},
    {"Male", "5", "0", "0", "No info", "18.8", "6.2", "85", "0"},
    {"Male", "34", "0", "0", "never", "31.16", "5.8", "90", "0"}
};

for(int i = 0; i < data4.length; i++){
    patientData p = new patientData();

    p.setAge(Double.parseDouble(data4[i][1]));
    p.setHypertension(Integer.parseInt(data4[i][2]));
    p.setHeartDisease(Integer.parseInt(data4[i][3]));
    p.setSmokingHostory(data4[i][4]);
    p.setBMI(Double.parseDouble(data4[i][5]));
    p.setHbA1cLevel(Double.parseDouble(data4[i][6]));
    p.setBloodGlucose(Integer.parseInt(data4[i][7]));
    p.setDiabetes(Integer.parseInt(data4[i][8]));

    temp[i] = p;
}

testNode = new Node();
testNode.setData(temp);
testTree.stopCond(testNode);
System.out.println("stopCond: " + testTree.stopCond(testNode));
System.out.println("Purity: " + testTree.purity(testNode));

randomForest testForest = new randomForest();
patientData[] emptyData = new patientData[0];

// Attempt to build a tree using the empty dataset.
tree emptyTree = testForest.buildForest(emptyData);

// Check the root's data.
System.out.println("Root data length: " + emptyTree.Root.getData().length);

temp = new patientData[5];

String[][] row5 = {
    {"Female", "53", "0", "0", "former", "27.32", "7", "159", "1"},
    {"Female", "67", "0", "0", "never", "63.48", "8.8", "155", "1"},
    {"Female", "36", "0", "0", "current", "32.27", "6.2", "220", "1"},
    {"Male", "5", "0", "0", "No info", "18.8", "6.2", "85", "0"},
    {"Male", "34", "0", "0", "never", "31.16", "5.8", "90", "0"}
};

for(int i = 0; i < row5.length; i++){
    patientData p = new patientData();

    p.setAge(Double.parseDouble(row5[i][1]));
    p.setHypertension(Integer.parseInt(row5[i][2]));
    p.setHeartDisease(Integer.parseInt(row5[i][3]));
    p.setSmokingHostory(row5[i][4]);
    p.setBMI(Double.parseDouble(row5[i][5]));
    p.setHbA1cLevel(Double.parseDouble(row5[i][6]));
    p.setBloodGlucose(Integer.parseInt(row5[i][7]));
    p.setDiabetes(Integer.parseInt(row5[i][8]));

    temp[i] = p;
}

// Test buildForest.
testTree = testForest.buildForest(temp);

// Check results.
System.out.println("Root data length: " + testTree.Root.getData().length);
System.out.println("Root purity: " + testTree.purity(testTree.Root));
System.out.println("Root feature ID: " + testTree.Root.getFeatureID());
System.out.println("Left child exists: " + (testTree.Root.getLeftChild() != null));
System.out.println("Right child exists: " + (testTree.Root.getRightChild() != null));

patientData[] empty = new patientData[1];
patientData cleaner = new patientData();
empty[0] = cleaner.clean(empty[0]);
System.out.println("Test 1: Clean method with empty array passed" + empty[0]);
    
empty = new patientData[1];

patientData patient;
patient = new patientData();
patient.setAge(76);
patient.setHypertension(0);
patient.setHeartDisease(1);
patient.setSmokingHostory("Never");
patient.setBMI(20.14);
patient.setHbA1cLevel(4);
patient.setBloodGlucose(124);
patient.setDiabetes(0);

empty[0] = patient;
empty[0].clean(empty);
System.out.println("Test 2: Clean method with one element array passed" + empty[0]);

empty = new patientData[1];

patient = new patientData();
patient.setAge(250);
patient.setHypertension(-2);
patient.setHeartDisease(4);
patient.setSmokingHostory("Never");
patient.setBMI(500.00);
patient.setHbA1cLevel(50.0);
patient.setBloodGlucose(1000);
patient.setDiabetes(5);

empty[0] = patient;
empty[0].clean(empty);
System.out.println("Test 3: Clean method with one element array passed" + empty[0]);

empty = new patientData[1];

patient = new patientData();
patient.setAge(50);
patient.setHypertension(1);
patient.setHeartDisease(0);
patient.setSmokingHostory("Current");
patient.setBMI(27.32);
patient.setHbA1cLevel(5.7);
patient.setBloodGlucose(260);
patient.setDiabetes(1);

empty[0] = patient;
empty[0].clean(empty);
System.out.println("Test 4: Clean method with one element array passed" + empty[0]);



//Exact same rows for compare
patientDataCompare temporary = new patientDataCompare();
patient = new patientData();

patient.setAge(36.0);
patient.setHypertension(0);
patient.setHeartDisease(0);
patient.setSmokingHostory("current");
patient.setBMI(23.45);
patient.setHbA1cLevel(5.0);
patient.setBloodGlucose(155);
patient.setDiabetes(0);

temp = new patientData[1];
temp[0] = patient;
temporary.setHealthyData(temp);

double sim = temporary.compareData(patient);
System.out.println("Similarity: "+sim);
System.out.println("Diff List: "+temporary.getDifference());

//Completely different Rows
patient = new patientData();

patient.setAge(36.0);
patient.setHypertension(0);
patient.setHeartDisease(0);
patient.setSmokingHostory("current");
patient.setBMI(23.45);
patient.setHbA1cLevel(5.0);
patient.setBloodGlucose(155);
patient.setDiabetes(0);

patientData tempPatient = new patientData();

tempPatient.setAge(50.0);
tempPatient.setHypertension(1);
tempPatient.setHeartDisease(1);
tempPatient.setSmokingHostory("Never");
tempPatient.setBMI(27.32);
tempPatient.setHbA1cLevel(5.7);
tempPatient.setBloodGlucose(260);
tempPatient.setDiabetes(1);

temp = new patientData[1];
temp[0] = tempPatient;
temporary.setHealthyData(temp);

sim = temporary.compareData(patient);
System.out.println("Similarity: "+sim);
System.out.println("Diff List: "+temporary.getDifference());

//Some consistancy in the rows
patient = new patientData();

patient.setAge(36.0);
patient.setHypertension(0);
patient.setHeartDisease(0);
patient.setSmokingHostory("current");
patient.setBMI(23.45);
patient.setHbA1cLevel(5.0);
patient.setBloodGlucose(155);
patient.setDiabetes(0);

tempPatient = new patientData();

tempPatient.setAge(32.0);
tempPatient.setHypertension(0);
tempPatient.setHeartDisease(0);
tempPatient.setSmokingHostory("current");
tempPatient.setBMI(25.91);
tempPatient.setHbA1cLevel(5.2);
tempPatient.setBloodGlucose(155);
tempPatient.setDiabetes(0);

temp = new patientData[1];
temp[0] = patient;

sim = temporary.compareData(patient);
System.out.println("Similarity: "+sim);
System.out.println("Diff List: "+temporary.getDifference());

datasetManager manager = new datasetManager();
manager.setDataset();

// Separate the first 80,000 entries for training.
patientData[] trainingData = new patientData[80000];

for(int i = 0; i < 80000; i++){
    trainingData[i] = manager.Dataset[i];
}

// Separate the last 20,000 entries for testing.
patientData[] testingData = new patientData[20000];

for(int i = 0; i < 20000; i++){
    testingData[i] = manager.Dataset[i + 80000];
}

// Build the forest using only training data.
testForest = new randomForest();
testForest.buildForest(trainingData);

// Test predictions against the actual labels.
int correct = 0;

for(int i = 0; i < testingData.length; i++){
    testForest.setPredictData(testingData[i]);
    int prediction = testForest.makePrediction(1);
    if(prediction == testingData[i].getDiabetes()){
        correct++;
    }
}

double accuracy = (double) correct / testingData.length * 100;

System.out.println("\nRandom Forest Accuracy Test");
System.out.println("Correct predictions: " + correct + "/20000");
System.out.println("Accuracy: " + accuracy + "%");

if(accuracy >= 80){
    System.out.println("PASSED: Accuracy is at least 80%.");
}
else{
    System.out.println("FAILED: Accuracy is below 80%.");
}
    }
}
