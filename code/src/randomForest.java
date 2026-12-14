public class randomForest {
    tree[] trees;
    int amountTree, prediction;
    patientData predictData;

    public randomForest(){
        this.amountTree = 100;
        this.prediction = -1;
        this.trees = new tree[amountTree];
        this.predictData = null;
    }

    public void setTrees(tree trees, int index){
        this.trees[index] = trees;
    }

    public tree[] getTrees(){
        return this.trees;
    }
    public void setPredictData(patientData predictData){
        this.predictData = predictData;
    }
    public patientData getPredictData(){
        return predictData;
    }
    public void setPrediction(int prediction){
        this.prediction = prediction;
    }
    public int getPrediction(){
        return this.prediction;
    }

    public tree buildForest(patientData[] data){
        tree temp = new tree(data);
        temp.split();
        return temp;
    }

    public int makePrediction(int choice){
        int[] results = new int[100];
        for(int i = 0; i < 100; i++){
            results[i] = trees[i].traverse(this.predictData);
        }
        int pos = 0;
        for(int j = 0; j < 100; j++){
            if(results[j] == 1){
                pos++;
            }
        }
        System.out.println("Diabetic votes: " + pos);
        System.out.println("Healthy votes: " + (100 - pos));
        if(choice == 1){
            double accuracy = calculateAccuracy(results);
            System.out.println("The accuracy of this prediction is: "+accuracy);
        }
        if(pos >= 50){
            return 1;
        }else{
            return 0;
        }
    }

    public double calculateAccuracy(int[] results){
        double acc = 0.0;
        for(int i = 0; i < results.length; i++){
            if(results[i] == this.predictData.getDiabetes()){
                acc += 1;
            }
        }
        return acc;
    }

    public patientData[] requestData(datasetManager manager){
        return manager.bootstrap();
    }
}
