public class Node{
    Node leftChild, rightChild;
    int featureID;
    double threshold;
    patientData[] data;
    boolean expand;

    public Node(){
        this.leftChild = null;
        this.rightChild = null;
        this.threshold = 0.0;
        this.featureID = -1;
        this.data = null;
        this.expand = true;
    }

    public void setLeftChild(Node child){
        this.leftChild = child;
    }
    public void setRightChild(Node child){
        this.rightChild = child;
    }
    public void setFeatureID(int ID){
        this.featureID = ID;
    }
    public void setThreshold(double threshold){
        this.threshold = threshold;
    }
    public void setData(patientData[] data){
        this.data = data;
    }
    public void setExpand(boolean expand){
        this.expand = expand;
    }
    public Node getLeftChild(){
        return this.leftChild;
    }
    public Node getRightChild(){
        return this.rightChild;
    }
    public int getFeatureID(){
        return this.featureID;
    }
    public double getThreshold(){
        return this.threshold;
    }
    public patientData[] getData(){
        return this.data;
    }
    public boolean getExpand(){
        return this.expand;
    }
}
