import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.File;
public class ImgQuadTree {
    QTNode root ;
    Scanner searchIntoTheFile = null;
    public ImgQuadTree(String filename){
        try {
            searchIntoTheFile = new Scanner(new File(filename));
            this.root = getAllChildren();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private QTNode getAllChildren() {
        if (!searchIntoTheFile.hasNext()) { // reach the end
            return null;
        }
        int value = Integer.parseInt(searchIntoTheFile.nextLine());
        QTNode node = new QTNode(value);
        if (value == -1) { // it has children so do rec
            for (int positionOfTheChild = 0; positionOfTheChild < 4; positionOfTheChild++) {
                node.addChild(getAllChildren(), positionOfTheChild);
            }
        }
        return node;
    }

    public int getNumNodes() {
        int numberOfNodes = 0;
        return getNumNodes(root,numberOfNodes);
    }
    private int getNumNodes(QTNode root, int numberOfNodes){
        if (root == null){ //find an end part
            return numberOfNodes;
        }
        numberOfNodes = 1;
        if (root.getValue() == -1) {
            for (QTNode child : root.getReferences()) { // to move through every child
                numberOfNodes += getNumNodes(child,numberOfNodes);
            }
        }
        return numberOfNodes;

    }

    public int getNumLeaves() {
        int numberOfLeaves = 0;
        return getNumLeaves(root,numberOfLeaves) ;		// rec
    }

    private int getNumLeaves(QTNode root ,int numberOfLeaves) {
        if (root == null) {
            return 0; // to stop the code
        }
        if (root.getValue() != -1) {
            return 1; // here we found a leave
        }
        numberOfLeaves= 0;
        if (root.getValue() == -1) { // here if the node is not a leave node
            for (QTNode child : root.getReferences()) {
                numberOfLeaves += getNumLeaves(child,numberOfLeaves);
            }
        }
        return numberOfLeaves;
    }

    public int[][] getImageArray(){
        int[][] imageArray = new int[256][256];
        int numberOfNodesNeedToBeFilled = 256;
        int x = 0, y = 0;
        return getImageArray(root,imageArray,x,y ,numberOfNodesNeedToBeFilled);	// STUB: REMOVE THIS LINE
    }

    private int[][] getImageArray( QTNode root,int[][] imageArray,int x,int y, int numberOfNodesNeedToBeFilled) {
        if (root == null){
            return imageArray;
        }
        if (root.getValue() ==-1){
            numberOfNodesNeedToBeFilled = numberOfNodesNeedToBeFilled/2; // here we split the size to
            // at the first quarter
            getImageArray(root.getReferences()[0],imageArray,x,y, numberOfNodesNeedToBeFilled);
            // at the second quarter
            getImageArray(root.getReferences()[1],imageArray,x+numberOfNodesNeedToBeFilled,y,numberOfNodesNeedToBeFilled );
            // at the third quarter
            getImageArray(root.getReferences()[2],imageArray,x,y+numberOfNodesNeedToBeFilled,numberOfNodesNeedToBeFilled);
            // at the fourth quarter
            getImageArray(root.getReferences()[3],imageArray,x+numberOfNodesNeedToBeFilled,y+numberOfNodesNeedToBeFilled
                    ,numberOfNodesNeedToBeFilled );

        }else{ // here if we found a leave node so add it until it fulfil the size given (which is updated  size)
            for (int i = 0; i < numberOfNodesNeedToBeFilled; i++) {
                for (int j = 0; j < numberOfNodesNeedToBeFilled; j++) {
                    imageArray[y + i][x + j] = root.getValue();
                }
            }

        }
        return imageArray;
    }


    private class QTNode {
        int value ;
        QTNode[] references = new QTNode[4];
        public QTNode(int value){
            this.value = value;
        }
        /*public QTNode(int value,QTNode firstChild){
            this.value = value;
            this.references[0] = firstChild;

        }*/
        public QTNode[] getReferences(){
            return this.references;
        }
        public void addChild(QTNode Child , int IndexOfTheChild){
            this.references[IndexOfTheChild] = Child;
        }
        public int getValue(){
            return this.value;
        }

    }
}