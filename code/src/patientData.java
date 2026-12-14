public class patientData {
    int hypertension, heartDisease, bloodGlucose, diabetes;
    double age, BMI, HbA1cLevel;
    String smokingHistory;

    public patientData(){ //default constructor
        this.age = 0.0;
        this.hypertension = 0;
        this.heartDisease = 0;
        this.bloodGlucose = 0;
        this.diabetes = 0;
        this.BMI = 0.0;
        this.HbA1cLevel = 0.0;
        this.smokingHistory = null;
    }

    //setters and getters
    public void setAge(double age){
        this.age = age;
    }
    public void setHypertension(int hypertension){
        this.hypertension = hypertension;
    }
    public void setHeartDisease(int heartDisease){
        this.heartDisease = heartDisease;
    }
    public void setBloodGlucose(int bloodGlucose){
        this.bloodGlucose = bloodGlucose;
    }
    public void setDiabetes(int diabetes){
        this.diabetes = diabetes;
    }
    public void setBMI(double BMI){
        this.BMI = BMI;
    }
    public void setHbA1cLevel(double HbA1cLevel){
        this.HbA1cLevel = HbA1cLevel;
    }
    public void setSmokingHostory(String smokingHistory){
        this.smokingHistory = smokingHistory;
    }
    public double getAge(){
        return this.age;
    }
    public int getHypertension(){
        return this.hypertension;
    }
    public int getHeartDisease(){
        return this.heartDisease;
    }
    public int getBloodGlucose(){
        return this.bloodGlucose;
    }
    public int getDiabetes(){
        return this.diabetes;
    }
    public double getBMI(){
        return this.BMI;
    }
    public double getHbA1cLevel(){
        return this.HbA1cLevel;
    }
    public String getSmokingHistory(){
        return this.smokingHistory;
    }
    
    public patientData[] clean(patientData[] data){ //cleans the missing or wrong dataset values to a default number
        if (data == null) {
            return null;
        }
        patientData[] temp = data;
        for(int i = 0; i < temp.length; i++){
            if(temp[i] != null){
                temp[i] = clean(temp[i]);
            }
        }
        return temp;
    }

    public patientData clean(patientData data){
        if (data == null) {
            return null;
        }
        patientData temp = data;
            if(temp.getAge() < 0){
                temp.setAge(0.0);
            }
            if(temp.getHypertension() != 0 && temp.getHypertension() != 1){
                temp.setHypertension(0);
            }
            if(temp.getHeartDisease() != 0 && temp.getHeartDisease() != 1){
                temp.setHeartDisease(0);
            }
            if(temp.getBloodGlucose() < 20){
                temp.setBloodGlucose(20);
            }else if(temp.getBloodGlucose() > 600){
                temp.setBloodGlucose(600);
            }
            if(temp.getDiabetes() != 0 && temp.getDiabetes() != 1){
                if(temp.getDiabetes() != -1){
                    temp.setDiabetes(0);
                }
            }
            if(temp.getBMI() < 10){
                temp.setBMI(10.0);
            }else if(temp.getBMI() > 100){
                temp.setBMI(100.0);
            }
            if(temp.getHbA1cLevel() < 3){
                temp.setHbA1cLevel(3.0);
            }else if(temp.getHbA1cLevel() > 25){
                temp.setHbA1cLevel(25.0);
            }
            if(temp.getSmokingHistory() == null){
                temp.setSmokingHostory("No Info");
            }
            if(!temp.getSmokingHistory().equals("Never") && !temp.getSmokingHistory().equals("unknown") && !temp.getSmokingHistory().equals("current") &&
               !temp.getSmokingHistory().equals("ever") && !temp.getSmokingHistory().equals("No Info") && !temp.getSmokingHistory().equals("Not Current") &&
               !temp.getSmokingHistory().equals("former")){
                temp.setSmokingHostory("No Info");
            }
        return temp;
    }

    public String toString(){
    return "Age: " + age +
           " | Hypertension: " + hypertension +
           " | Heart Disease: " + heartDisease +
           " | Smoking History: " + smokingHistory +
           " | BMI: " + BMI +
           " | HbA1c: " + HbA1cLevel +
           " | Blood Glucose: " + bloodGlucose +
           " | Diabetes: " + diabetes;
}
}
