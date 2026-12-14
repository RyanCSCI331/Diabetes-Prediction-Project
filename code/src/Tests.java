public class Tests {
    public static void main(String[] args) {
        patientData[] temp = new patientData[6];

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
        
    }
}
