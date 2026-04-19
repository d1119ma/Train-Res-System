package com.mycompany.engg;

public class BSTNode {
    Employee employee;
    BSTNode left;
    BSTNode right;
    int height; // للتطوير المستقبلي لـ AVL Tree

    public BSTNode(Employee employee) {
        this.employee = employee;
        this.left = null;
        this.right = null;
        this.height = 1;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }
}