package splay;

public class Node {
    private Node leftNode,rightNode,parent;
    private int data;

    public Node(int data) {
        this.data=data;
        setLeftNode(null);
        setRightNode(null);
        setParent(null);
    }

    public Node getLeftNode() { return leftNode; }
    public void setLeftNode(Node leftNode) { this.leftNode = leftNode; }
    public Node getRightNode() { return rightNode; }
    public void setRightNode(Node rightNode) { this.rightNode = rightNode; }
    public Node getParent() { return parent; }
    public void setParent(Node parent) { this.parent = parent; }
    public int getData() { return data; }
}
