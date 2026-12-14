public class doctor {
    int predictionResults;
    patientData patient;
    double[][] compare;

    public doctor(){
        this.predictionResults = -1;
        this.patient = null;
        this.compare = new double[2][];
    }

    public void setPredictionResults(int results){
        this.predictionResults = results;
    }
    public int getPredictionResults(){
        return this.predictionResults;
    }
    public void setPatient(patientData patient){
        this.patient = patient;
    }
    public patientData getPatient(){
        return this.patient;
    }
    public void setCompare(double[] comparison, int index){
        this.compare[index] = comparison;
    }
    public double[][] getCompare(){
        return this.compare;
    }

    public void requestPrediction(patientData patient, datasetManager manager){
        patient.clean(patient);
        manager.setData(patient);
    }

    public void requestModel(datasetManager manager){
        manager.cleanDataset();
    }

    public void requestComparison(patientData patient, datasetManager manager){
        patient.clean(patient);
        manager.setData(patient);
    }
}
