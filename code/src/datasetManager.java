import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Random;

public class datasetManager<T> {
    patientData[] Dataset;
    patientData data;
    patientData[] bootstrappedInfo;
    HashSet<patientData> unique;

    public datasetManager(){
        this.Dataset = new patientData[100000];
        this.data = null;
        this.bootstrappedInfo = null;
        this.unique = new HashSet<>();
    }

    public void setDataset(){
        String resourcePath = "resources/diabetes_prediction_dataset.csv";
        
        try(BufferedReader br = new BufferedReader(new FileReader(resourcePath))){
        String line;

        int i = 0;
        while((line = br.readLine()) != null){
            String[] values = line.split(",");
            patientData temp = new patientData();
            temp.setAge(Double.parseDouble(values[1]));
            temp.setHypertension(Integer.parseInt(values[2]));
            temp.setHeartDisease(Integer.parseInt(values[3]));
            temp.setBloodGlucose(Integer.parseInt(values[7]));
            temp.setDiabetes(Integer.parseInt(values[8]));
            temp.setBMI(Double.parseDouble(values[5]));
            temp.setHbA1cLevel(Double.parseDouble(values[6]));
            temp.setSmokingHostory(values[4]);
            Dataset[i] = temp;
            i++;
        }
        }catch(IOException e){
            e.printStackTrace();
        }  

    }

    public patientData[] getDataset(){
        return this.Dataset;
    }

    public patientData getRow(int index){
        return this.Dataset[index];
    }

    public void setData(patientData data){
        this.data = data;
    }

    public patientData getData(){
        return this.data;
    }

    public void setBootstrappedInfo(patientData[] Info){
        this.bootstrappedInfo = Info;
    }

    public patientData[] getBootstrappedInfo(){
        return this.bootstrappedInfo;
    }

    public void cleanDataset(){
        for(int i = 0; i < 100000; i++){
            Dataset[i] = Dataset[i].clean(Dataset[i]);
        }
    }

    public patientData[] bootstrap(){
    ArrayList<patientData> healthy = new ArrayList<>();
    ArrayList<patientData> diabetic = new ArrayList<>();

    Random generate = new Random();

    // Separate records by their diabetes label.
    for(patientData p : Dataset){
        if(p.getDiabetes() == 0){
            healthy.add(p);
        }
        else if(p.getDiabetes() == 1){
            diabetic.add(p);
        }
    }

    patientData[] temp = new patientData[20000];

    // Randomly determine the number of healthy records.
    int healthyAmount = generate.nextInt(4001) + 10000;
    int diabeticAmount = 20000 - healthyAmount;

    // Fill the healthy portion.
    for(int i = 0; i < healthyAmount; i++){
        temp[i] = healthy.get(generate.nextInt(healthy.size()));
    }

    // Fill the diabetic portion.
    for(int i = healthyAmount; i < 20000; i++){
        temp[i] = diabetic.get(generate.nextInt(diabetic.size()));
    }

    return temp;
    }
}
