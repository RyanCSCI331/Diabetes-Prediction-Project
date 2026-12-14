public class patientDataCompare {
    double[] Similarity;
    double[] Difference;
    patientData patientInfo;
    patientData[] healthyData;

    public patientDataCompare() {
        this.Similarity = new double[5];
        this.Difference = new double[5];
        this.patientInfo = null;
        this.healthyData = null;
    }

    // Matches UML <T>[] requestHealthyData() signature while returning healthy patientData records
    public patientData[] requestHealthyData(datasetManager<?> manager) {
        if (manager == null || manager.getDataset() == null) {
            this.healthyData = new patientData[0];
            return this.healthyData;
        }

        patientData[] fullDataset = manager.getDataset();
        int healthyCount = 0;

        for (int i = 0; i < fullDataset.length; i++) {
            patientData row = fullDataset[i];
            if (row != null && row.getDiabetes() == 0) {
                healthyCount++;
            }
        }

        patientData[] healthy = new patientData[healthyCount];
        int idx = 0;
        for (int i = 0; i < fullDataset.length; i++) {
            patientData row = fullDataset[i];
            if (row != null && row.getDiabetes() == 0) {
                healthy[idx] = row;
                idx++;
            }
        }

        this.healthyData = healthy;
        return this.healthyData;
    }

    // Compares patientInfo against healthyData and returns an overall similarity score (0.0 to 1.0)
    public double compareData(patientData patientInfo) {
        this.patientInfo = patientInfo;

        if (this.patientInfo == null || this.healthyData == null || this.healthyData.length == 0) {
            return 0.0;
        }

        double sumAge = 0.0;
        double sumHypertension = 0.0;
        double sumHeartDisease = 0.0;
        double sumBMI = 0.0;
        double sumHbA1c = 0.0;
        double sumGlucose = 0.0;
        int validCount = 0;

        for (int i = 0; i < this.healthyData.length; i++) {
            patientData h = this.healthyData[i];
            if (h != null) {
                sumAge += h.getAge();
                sumHypertension += h.getHypertension();
                sumHeartDisease += h.getHeartDisease();
                sumBMI += h.getBMI();
                sumHbA1c += h.getHbA1cLevel();
                sumGlucose += h.getBloodGlucose();
                validCount++;
            }
        }

        if (validCount == 0) {
            return 0.0;
        }

        double avgAge = sumAge / validCount;
        double avgHypertension = sumHypertension / validCount;
        double avgHeartDisease = sumHeartDisease / validCount;
        double avgBMI = sumBMI / validCount;
        double avgHbA1c = sumHbA1c / validCount;
        double avgGlucose = sumGlucose / validCount;

        // Feature differences (patient value minus healthy baseline average)
        double diffAge = this.patientInfo.getAge() - avgAge;
        double diffBMI = this.patientInfo.getBMI() - avgBMI;
        double diffHbA1c = this.patientInfo.getHbA1cLevel() - avgHbA1c;
        double diffGlucose = this.patientInfo.getBloodGlucose() - avgGlucose;
        double diffComorbidity = ((this.patientInfo.getHypertension() + this.patientInfo.getHeartDisease()) / 2.0)
                - ((avgHypertension + avgHeartDisease) / 2.0);

        this.Difference = new double[] {
            diffAge,
            diffBMI,
            diffHbA1c,
            diffGlucose,
            diffComorbidity
        };

        // Normalized similarity scores per metric (clamped between 0.0 and 1.0)
        double simAge = clamp01(1.0 - (Math.abs(diffAge) / 100.0));
        double simBMI = clamp01(1.0 - (Math.abs(diffBMI) / 90.0));
        double simHbA1c = clamp01(1.0 - (Math.abs(diffHbA1c) / 22.0));
        double simGlucose = clamp01(1.0 - (Math.abs(diffGlucose) / 580.0));
        double simComorbidity = clamp01(1.0 - Math.abs(diffComorbidity));

        this.Similarity = new double[] {
            simAge,
            simBMI,
            simHbA1c,
            simGlucose,
            simComorbidity
        };

        double totalSimilarity = 0.0;
        for (int i = 0; i < this.Similarity.length; i++) {
            totalSimilarity += this.Similarity[i];
        }

        return totalSimilarity / this.Similarity.length;
    }

    public void sendComparison(double[] Similarity, double[] Difference) {
        if (Similarity != null) {
            this.Similarity = Similarity;
        }
        if (Difference != null) {
            this.Difference = Difference;
        }

        String[] labels = { "Age", "BMI", "HbA1c", "Blood Glucose", "Comorbidities" };
        System.out.println("=== Patient vs. Healthy Baseline Comparison ===");
        if (this.patientInfo != null) {
            System.out.println("Patient -> Age: " + this.patientInfo.getAge()
                    + ", BMI: " + this.patientInfo.getBMI()
                    + ", HbA1c: " + this.patientInfo.getHbA1cLevel()
                    + ", Glucose: " + this.patientInfo.getBloodGlucose());
        }
        for (int i = 0; i < labels.length; i++) {
            double sim = (this.Similarity != null && i < this.Similarity.length) ? this.Similarity[i] : 0.0;
            double diff = (this.Difference != null && i < this.Difference.length) ? this.Difference[i] : 0.0;
            System.out.printf("%s -> Difference: %.2f | Similarity: %.2f%n", labels[i], diff, sim);
        }
    }

    // Matches UML <T> get() and <T> set() methods
    @SuppressWarnings("unchecked")
    public <T> T get() {
        return (T) this.patientInfo;
    }

    public <T> void set(T value) {
        if (value instanceof patientData) {
            this.patientInfo = (patientData) value;
        } else if (value instanceof patientData[]) {
            this.healthyData = (patientData[]) value;
        }
    }

    public double[] getSimilarity() {
        return this.Similarity;
    }

    public double[] getDifference() {
        return this.Difference;
    }

    public patientData getPatientInfo() {
        return this.patientInfo;
    }

    public void setPatientInfo(patientData patientInfo) {
        this.patientInfo = patientInfo;
    }

    private double clamp01(double value) {
        if (value < 0.0) {
            return 0.0;
        }
        if (value > 1.0) {
            return 1.0;
        }
        return value;
    }

    public void setHealthyData(patientData[] healthy){
        this.healthyData = healthy;
    }
}
