package com.surendra.datastructures.tree;

public class Tree {

    BinaryTree root;


    public void insert(int value) {
        if (root == null) {
            root = new BinaryTree(value);
        } else {
            root.insert(value);
        }
    }

    public void inOrderTraversal() {
        if (root != null) {
            root.inOrderTraversal();
        }
    }
    
}
