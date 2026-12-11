package trees;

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
    	throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /*
     * This method should return the number of nodes in the current BST whose
     * values are between a and b inclusive (so 0 if a > b). This method
     * should be efficient, meaning you should use the special binary search
     * tree property to avoid traversing unnecessary parts of the tree.
     */
    public int numInRange(int a, int b) {
    	throw new UnsupportedOperationException("Not implemented yet");

    }
    /*
     * This method should return true if the target int is in the current BST
     * and false otherwise.
     * This method should be efficient, meaning it should use the BST
     * property to avoid traversing unnecessary parts of the tree.
     */
    public boolean search(int target) {
    	throw new UnsupportedOperationException("Not implemented yet");
    }
    
}
