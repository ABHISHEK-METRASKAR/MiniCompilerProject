public class Node {
    String value;
    Node left, right;

    Node(String value) {
        this.value = value;
    }

    Node(String value, Node left, Node right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }
}
