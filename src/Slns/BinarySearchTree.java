package Slns;

public class BinarySearchTree {

	private static class Node{

		private int data;
	    private Node left, right;

	    public Node(int data) {
	        this.data= data;
	        left= right= null;
	    }

	}

	private Node root= null;


	/*
	 * This is the insert method from lecture (lecture24-examples in your
	 * svn repositories). You do not need to change it.
	 */

    // insert() returns false if its parameter value is already present in
    // the tree, and true otherwise
    public boolean insert(int value) {
        Node travel= root, prev= null;
        boolean result= true;

        // First see if value is in the tree.  Similar to a linked list
        // traversal of the type where when we find an element that we want
        // to do something with we've gone one element too far.  One
        // solution is to use two references to traverse, which is what this
        // method does- prev always goes one element or node behind current.
        // The difference between searching for an element in a list and
        // what this method is doing is that it has to determine whether to
        // go left or right.
        while (travel != null && travel.data != value) {
            prev= travel;
            if (value < travel.data)
                travel= travel.left;
            else travel= travel.right;
        }

        if (travel != null)
            result= false;  // already present
        else
            if (root == null)  // case where the tree is empty
                root= new Node(value);
            else
                // determine whether value should be the left or right child
                // of its parent (which prev refers to)
                if (value < prev.data)
                    prev.left= new Node(value);
                else prev.right= new Node(value);

        return result;
    }
    
    /*
     * This method should return true if the current binary search
     * tree is full and false otherwise.
     * A tree is full if every node has either 0 or 2 children; the empty
     * tree is considered full.
     */
    public boolean isFull() {
    	return isFull(root);
    }

    private boolean isFull(Node n) {
    	boolean result;
    	if (n == null) {
    		result = true;
    	} else if (n.left == null && n.right == null) {
    		// leaf: 0 children
    		result = true;
    	} else if (n.left == null || n.right == null) {
    		// exactly one child: not full
    		result = false;
    	} else {
    		// two children: full only if both subtrees are full
    		result = isFull(n.left) && isFull(n.right);
    	}
    	return result;
    }

    /*
     * This method should return the number of nodes in the current BST whose
     * values are between a and b inclusive (so 0 if a > b). This method
     * should be efficient, meaning you should use the special binary search
     * tree property to avoid traversing unnecessary parts of the tree.
     */
    public int numInRange(int a, int b) {
    	return numInRange(root, a, b);
    }

    private int numInRange(Node n, int a, int b) {
    	int result;
    	if (n == null) {
    		result = 0;
    	} else if (n.data < a) {
    		// n and everything in its left subtree is too small
    		result = numInRange(n.right, a, b);
    	} else if (n.data > b) {
    		// n and everything in its right subtree is too big
    		result = numInRange(n.left, a, b);
    	} else {
    		// n is in range, so both sides might contain more in-range values
    		result = 1 + numInRange(n.left, a, b) + numInRange(n.right, a, b);
    	}
    	return result;
    }

    /*
     * This method should return true if the target int is in the current BST
     * and false otherwise.
     * This method should be efficient, meaning it should use the BST
     * property to avoid traversing unnecessary parts of the tree.
     */
    public boolean search(int target) {
    	Node travel = root;
    	boolean found = false;
    	while (travel != null && !found) {
    		if (target == travel.data) {
    			found = true;
    		} else if (target < travel.data) {
    			travel = travel.left;
    		} else {
    			travel = travel.right;
    		}
    	}
    	return found;
    }

}
