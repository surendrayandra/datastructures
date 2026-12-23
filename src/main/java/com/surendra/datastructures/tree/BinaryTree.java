package com.surendra.datastructures.tree;

public class BinaryTree {


    int data;
    BinaryTree left;
    BinaryTree right;


    public BinaryTree(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

    public void insert(int value) {
      
        if(value==data){
            return;
        }
        if(value<data){
            if(left==null){
                left=new BinaryTree(value);
            }else{
                left.insert(value);
            }
        }else{
            if(right==null){
                right=new BinaryTree(value);
            }else{
                right.insert(value);
            }
        }
    }

    public void inOrderTraversal() {
        if (left != null) {
            left.inOrderTraversal();
        }
        System.out.print(data + " ");
        if (right != null) {
            right.inOrderTraversal();
        }
    }
    
}
