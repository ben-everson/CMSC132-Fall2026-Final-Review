package trees;

/*
 * These methods are somewhat complicated because they combine both tree and
 * linked list coding principles, however they are interesting if you spend the
 * time to understand them
 */


public class NotBinaryTree {

	private TreeNode root = null;

	/*
	 * Each TreeNode in the tree has a linked list of LinkedListNodes, where
	 * each node in this linked list stores 1 of the children of the tree node
	 */
	private static class TreeNode {
		int data;
		LinkedListNode headChild = null;

		TreeNode(int data) {
			this.data = data;
		}

		private static class LinkedListNode{
			TreeNode child;
			LinkedListNode next;
		}
	}

	/*
	 * You do not need to change the helpers below. They are for building and
	 * printing a tree so you can test your methods. Values are assumed to be
	 * unique.
	 */

	// Makes a new root holding value (discarding any existing tree)
	public void setRoot(int value) {
		root = new TreeNode(value);
	}

	// Adds a child with childValue as the LAST child of the node holding
	// parentValue. Returns false (and changes nothing) if no such node exists.
	public boolean addChild(int parentValue, int childValue) {
		TreeNode parent = find(root, parentValue);
		if (parent == null) {
			return false;
		}
		TreeNode.LinkedListNode newNode = new TreeNode.LinkedListNode();
		newNode.child = new TreeNode(childValue);

		if (parent.headChild == null) {
			parent.headChild = newNode;
		} else {
			TreeNode.LinkedListNode last = parent.headChild;
			while (last.next != null) {
				last = last.next;
			}
			last.next = newNode;
		}
		return true;
	}

	private TreeNode find(TreeNode node, int value) {
		if (node == null) {
			return null;
		}
		if (node.data == value) {
			return node;
		}
		for (TreeNode.LinkedListNode cur = node.headChild; cur != null; cur = cur.next) {
			TreeNode found = find(cur.child, value);
			if (found != null) {
				return found;
			}
		}
		return null;
	}

	// Prints like 1(2(5,6),3,4): a node's value followed by its children in
	// parentheses (leaves have no parentheses). The empty tree is "".
	@Override
	public String toString() {
		return toString(root);
	}

	private String toString(TreeNode node) {
		if (node == null) {
			return "";
		}
		if (node.headChild == null) {
			return String.valueOf(node.data);
		}
		StringBuilder sb = new StringBuilder();
		sb.append(node.data).append('(');
		for (TreeNode.LinkedListNode cur = node.headChild; cur != null; cur = cur.next) {
			sb.append(toString(cur.child));
			if (cur.next != null) {
				sb.append(',');
			}
		}
		return sb.append(')').toString();
	}

	/*
	 * This method is given to you as an example of how these methods should
	 * look. It returns the number of nodes in the tree.
	 */
	public int countNodes() {
		return countNodes(root);
	}

	// Counts the given node plus every node in each of its children's subtrees
	private int countNodes(TreeNode node) {
		if (node == null) {
			return 0;
		}
		int count = 1; // this node
		// walk the linked list of children, recursing into each one
		for (TreeNode.LinkedListNode cur = node.headChild; cur != null; cur = cur.next) {
			count += countNodes(cur.child);
		}
		return count;
	}

	/*
	 * This method should find and return the largest int stored by any of the
	 * TreeNodes in the tree. If the tree is empty it should throw a
	 * NoSuchElementException.
	 */
	public int findMaxValue() {
		throw new UnsupportedOperationException("Not implemented yet");
	}

	/*
	 * This method should "invert" the tree. To invert the tree means to reverse
	 * the order of the children of every TreeNode, so for a TreeNode
	 * with children 1 -> 5 -> 4, after calling this method the children would be
	 * 4 -> 5 -> 1. Your method should not create any new nodes.
	 */
	public void invertTree() {
		throw new UnsupportedOperationException("Not implemented yet");
	}

}
