import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class TwoFourNode {
    List<Integer> keys;
    List<TwoFourNode> children;
    TwoFourNode parent;

    public TwoFourNode() {
        keys = new ArrayList<>();
        children = new ArrayList<>();
        parent = null;
    }

    public boolean isLeaf() {
        return children.isEmpty();
    }

    public void insertKey(int key) {
        keys.add(key);
        Collections.sort(keys);
    }

    public TwoFourNode getNextChild(int key) {
        int i = 0;
        while (i < keys.size() && key > keys.get(i)) {
            i++;
        }
        return children.get(i);
    }
}

public class TwoFourTree {
    private TwoFourNode root;

    public TwoFourTree() {
        root = new TwoFourNode();
    }

    public void insert(int key) {
        TwoFourNode node = root;

        while (!node.isLeaf()) {
            node = node.getNextChild(key);
        }

        node.insertKey(key);

        while (node != null && node.keys.size() > 3) {
            split(node);
            node = node.parent;
        }
    }

    private void split(TwoFourNode node) {
        System.out.println("Splitting node with keys: " + node.keys);

        int middleKey = node.keys.get(1);

        TwoFourNode left = new TwoFourNode();
        TwoFourNode right = new TwoFourNode();

        left.keys.add(node.keys.get(0));
        right.keys.add(node.keys.get(2));
        right.keys.add(node.keys.get(3));

        if (!node.isLeaf()) {
            left.children.add(node.children.get(0));
            left.children.add(node.children.get(1));

            right.children.add(node.children.get(2));
            right.children.add(node.children.get(3));
            right.children.add(node.children.get(4));

            for (TwoFourNode child : left.children) {
                child.parent = left;
            }

            for (TwoFourNode child : right.children) {
                child.parent = right;
            }
        }

        if (node == root) {
            root = new TwoFourNode();
            root.keys.add(middleKey);
            root.children.add(left);
            root.children.add(right);

            left.parent = root;
            right.parent = root;
        } else {
            TwoFourNode parent = node.parent;

            int index = parent.children.indexOf(node);
            parent.children.remove(index);

            parent.keys.add(middleKey);
            Collections.sort(parent.keys);

            parent.children.add(index, left);
            parent.children.add(index + 1, right);

            left.parent = parent;
            right.parent = parent;
        }
    }

    public void inorder() {
        System.out.print("Inorder: ");
        inorder(root);
        System.out.println();
    }

    private void inorder(TwoFourNode node) {
        if (node == null) return;

        if (node.isLeaf()) {
            for (int key : node.keys) {
                System.out.print(key + " ");
            }
        } else {
            int i;
            for (i = 0; i < node.keys.size(); i++) {
                inorder(node.children.get(i));
                System.out.print(node.keys.get(i) + " ");
            }
            inorder(node.children.get(i));
        }
    }
}
