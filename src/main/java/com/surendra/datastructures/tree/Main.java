package com.surendra.datastructures.tree;
public  class Main {
    public static void main(String[] args) {

        Tree tree = new Tree();
        tree.insert(30);
        tree.insert(10);
        tree.insert(36);
        tree.insert(41);
        tree.insert(88);
        tree.insert(9);
        tree.insert(3);
        tree.insert(11);

        System.out.println("In-order Traversal of the Binary Tree:");
        tree.inOrderTraversal();

       
    }
}