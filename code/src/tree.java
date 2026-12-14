import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.TreeSet;

public class tree{
    Node Root;
    Node Current;

    public tree(patientData[] bootstrapped){
        this.Root = new Node();
        this.Root.setData(bootstrapped);
        this.Current = null;
    }

    public void split(){
        Queue<Node> Q = new ArrayDeque<>();
        Q.add(this.Root);
        if(this.Root.getData() == null || this.Root.getData().length == 0){
            this.Root.setExpand(false);
            return;
        }
        while(!Q.isEmpty()){
            Node current = Q.poll();
            // Check stopping condition.
            if(purity(current) >= 1.00){
                current.setExpand(false);
            }

            // Check stopping condition.
            if(!stopCond(current)){
                current.setExpand(false);
                continue;
            }
            patientData[] data = current.getData();
            double bestGini = Double.MAX_VALUE;
            int bestFeature = -1;
            double bestThreshold = 0;

            int[] features = {0, 1, 2, 4, 5, 6};

            // Evaluate available features.
            for(int feature : features){
                TreeSet<Double> values = new TreeSet<>();
                    for(patientData p : data){
                        double value = 0;
                        switch(feature){
                            case 0: value = p.getAge(); break;
                            case 1: value = p.getHypertension(); break;
                            case 2: value = p.getHeartDisease(); break;
                            case 4: value = p.getBMI(); break;
                            case 5: value = p.getHbA1cLevel(); break;
                            case 6: value = p.getBloodGlucose(); break;
                        }
                        values.add(value);
                    }

                    // Binary features only need one threshold.
                    if(feature == 1 || feature == 2){
                    values.clear();
                    values.add(0.0);
                    values.add(1.0);
                    }

                    Double previous = null;

                    for(double value : values){

                    if(previous != null){

                        double threshold = (previous + value) / 2.0;

                        ArrayList<patientData> left = new ArrayList<>();
                        ArrayList<patientData> right = new ArrayList<>();

                        // Divide the data.
                        for(patientData p : data){

                            double featureValue = 0;

                            switch(feature){
                                case 0: featureValue = p.getAge(); break;
                                case 1: featureValue = p.getHypertension(); break;
                                case 2: featureValue = p.getHeartDisease(); break;
                                case 4: featureValue = p.getBMI(); break;
                                case 5: featureValue = p.getHbA1cLevel(); break;
                                case 6: featureValue = p.getBloodGlucose(); break;
                            }

                            if(featureValue <= threshold){
                                left.add(p);
                            }
                            else{
                                right.add(p);
                            }
                        }

                        if(left.isEmpty() || right.isEmpty()){
                            previous = value;
                            continue;
                        }

                        // Calculate Gini impurity.
                        int leftDiabetic = 0;
                        int rightDiabetic = 0;

                        for(patientData p : left){
                            if(p.getDiabetes() == 1){
                                leftDiabetic++;
                            }
                        }

                        for(patientData p : right){
                            if(p.getDiabetes() == 1){
                                rightDiabetic++;
                            }
                        }

                        double lp = (double) leftDiabetic / left.size();
                        double rp = (double) rightDiabetic / right.size();

                        double ln = 1 - lp;
                        double rn = 1 - rp;

                        double leftGini = 1 - lp * lp - ln * ln;
                        double rightGini = 1 - rp * rp - rn * rn;

                        double gini =
                        ((double) left.size() / data.length) * leftGini
                        + ((double) right.size() / data.length) * rightGini;

                        // Store the best split.
                        if(gini < bestGini){
                            bestGini = gini;
                            bestFeature = feature;
                            bestThreshold = threshold;
                        }
                    }

                    previous = value;
                }
            }

            // No valid split found.
            if(bestFeature == -1){
                current.setExpand(false);
                continue;
            }

            current.setFeatureID(bestFeature);
            current.setThreshold(bestThreshold);

            // Create the two datasets using the best split.
            ArrayList<patientData> left = new ArrayList<>();
            ArrayList<patientData> right = new ArrayList<>();

            for(patientData p : data){

                double value = 0;

                switch(bestFeature){
                    case 0: value = p.getAge(); break;
                    case 1: value = p.getHypertension(); break;
                    case 2: value = p.getHeartDisease(); break;
                    case 4: value = p.getBMI(); break;
                    case 5: value = p.getHbA1cLevel(); break;
                    case 6: value = p.getBloodGlucose(); break;
                }

                if(value <= bestThreshold){
                    left.add(p);
                }
                else{
                    right.add(p);
                }
            }

            // Create child nodes.
            Node leftChild = new Node();
            Node rightChild = new Node();

            leftChild.setData(left.toArray(new patientData[0]));
            rightChild.setData(right.toArray(new patientData[0]));

            current.setLeftChild(leftChild);
            current.setRightChild(rightChild);

            // Add children to the queue.
            Q.add(leftChild);
            Q.add(rightChild);
        }
    }

    public double purity(Node node){
        patientData[] data = node.getData();

        if(data.length == 0){
            return 0;
        }

        int diabetic = 0;

        for(patientData p : data){
            if(p.getDiabetes() == 1){
                diabetic++;
            }
        }

        double positive = (double) diabetic / data.length;
        double negative = 1 - positive;

        return Math.max(positive, negative);
    }

    public boolean stopCond(Node node){
        return node.getExpand();
    }

    public int traverse(patientData patient){
        Node current = this.Root;
        // Traverse the tree until reaching a leaf.
        while(current.getLeftChild() != null && current.getRightChild() != null){
            double value = 0;
            // Get the patient's value for the selected feature.
            switch(current.getFeatureID()){
                case 0: value = patient.getAge(); break;
                case 1: value = patient.getHypertension(); break;
                case 2: value = patient.getHeartDisease(); break;
                case 4: value = patient.getBMI(); break;
                case 5: value = patient.getHbA1cLevel(); break;
                case 6: value = patient.getBloodGlucose(); break;
            }
            // Follow the appropriate child.
            if(value <= current.getThreshold()){
                current = current.getLeftChild();
            }
            else{
                current = current.getRightChild();
            }
        }
        // Calculate the majority class in the leaf.
        patientData[] data = current.getData();
        int diabetic = 0;
        for(patientData p : data){
            if(p.getDiabetes() == 1){
                diabetic++;
            }
        }
        // Return the predicted class.
        if(diabetic > data.length / 2.0){
            return 1;
        }
        else{
            return 0;
        }
    }

    public String toString(){
    StringBuilder result = new StringBuilder();

    Queue<Node> Q = new ArrayDeque<>();
    Q.add(Root);

    while(!Q.isEmpty()){
        Node current = Q.poll();

        result.append("Feature ID: ").append(current.getFeatureID())
              .append(" | Threshold: ").append(current.getThreshold())
              .append("\n");

        if(current.getLeftChild() != null){
            Q.add(current.getLeftChild());
        }

        if(current.getRightChild() != null){
            Q.add(current.getRightChild());
        }
    }

    return result.toString();
}
}
