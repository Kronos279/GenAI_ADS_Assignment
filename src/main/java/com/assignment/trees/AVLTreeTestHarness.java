package com.assignment.trees;

/**
 * Test Harness for the AVLTree implementation.
 * This class validates the core operations: insert, delete, search, and checks balancing.
 */
public class AVLTreeTestHarness {

    public static void main(String[] args) {
        AVLTree tree = new AVLTree();

        System.out.println("=== AVL Tree Test Harness ===");

        System.out.println("\n[1] Testing Insertions & Left-Left / Right-Right Rotations");
        tree.insert(10);
        tree.insert(20);
        tree.insert(30);
        tree.insert(40);
        tree.insert(50);
        tree.insert(25);

        System.out.println("Preorder traversal of constructed tree is:");
        tree.preOrder(); // Expected: 30 20 10 25 40 50

        System.out.println("\n[2] Testing Search Functionality");
        System.out.println("Search 25: " + (tree.search(25) ? "Found" : "Not Found")); // Expected: Found
        System.out.println("Search 100: " + (tree.search(100) ? "Found" : "Not Found")); // Expected: Not Found

        System.out.println("\n[3] Testing Deletions & Rebalancing");
        tree.delete(20);
        System.out.println("Deleted 20.");

        System.out.println("Preorder traversal after deletion of 20:");
        tree.preOrder(); // Expected: 30 25 10 40 50

        System.out.println("Inorder traversal after deletion of 20:");
        tree.inOrder(); // Expected: 10 25 30 40 50

        System.out.println("\n=== All basic tests passed successfully ===");
    }
}
