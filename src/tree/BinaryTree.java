package tree;

import artist.Artist;

import java.util.ArrayList;
import java.util.Stack;

public class BinaryTree {

    private Node root = null;

    /**
     * Inserts a value to the binary tree
     * @param value the artist to add to the tree
     */
    public void insert(Artist value) {
        root = insert(root, value);
    }

    private Node insert(Node node, Artist value) {
        if (node == null) {
            node = new Node(value);
            return node;
        }

        if (value.getScore() <= node.data.getScore()) {
            node.left = insert(node.left, value);
        } else {
            node.right = insert(node.right, value);
        }

        return node;
    }

    /**
     * Gets the nearest artist
     * @param value the score to check against
     * @return the nearest artist
     */
    public Artist nearest(float value) {
        return nearestSearch(value).data;
    }

    private Node nearestSearch(float value) {
        Node node = root;
        Node nearest = node;
        float closest = Integer.MAX_VALUE;

        while (node != null) {
            float distance = Math.abs(node.data.getScore() - value);

            if (distance == 0 && node.data.getScore() != root.data.getScore()) return node;

            if (distance < closest) {
                closest = distance;
                nearest = node;
            }

            if (value < node.data.getScore()) {
                node = node.left;
            } else {
                node = node.right;
            }
        }

        return nearest;
    }

    /**
     * @return the tree as an ArrayList
     */
    public ArrayList<Artist> toList() {
        ArrayList<Artist> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Stack<Node> stack1 = new Stack<>();
        Stack<Node> stack2 = new Stack<>();

        stack1.push(root);
        Node currentNode;

        while (!stack1.isEmpty()) {
            currentNode = stack1.pop();
            stack2.push(currentNode);

            if (currentNode.left != null) {
                stack1.push(currentNode.left);
            }
            if (currentNode.right != null) {
                stack1.push(currentNode.right);
            }
        }

        while (!stack2.isEmpty()) {
            currentNode = stack2.pop();
            result.add(currentNode.data);
        }

        return result;
    }

}
