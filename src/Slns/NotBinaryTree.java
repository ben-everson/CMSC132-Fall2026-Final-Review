package Slns;

import java.util.NoSuchElementException;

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
		boolean result = false;
		TreeNode parent = find(root, parentValue);
		if (parent != null) {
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
			result = true;
		}
		return result;
	}

	private TreeNode find(TreeNode node, int value) {
		TreeNode result = null;
		if (node != null) {
			if (node.data == value) {
				result = node;
			} else {
				// stop as soon as one of the children's subtrees contains value
				TreeNode.LinkedListNode cur = node.headChild;
				while (cur != null && result == null) {
					result = find(cur.child, value);
					cur = cur.next;
				}
			}
		}
		return result;
	}

	// Prints like 1(2(5,6),3,4): a node's value followed by its children in
	// parentheses (leaves have no parentheses). The empty tree is "".
	@Override
	public String toString() {
		return toString(root);
	}

	private String toString(TreeNode node) {
		String result;
		if (node == null) {
			result = "";
		} else if (node.headChild == null) {
			result = String.valueOf(node.data);
		} else {
			StringBuilder sb = new StringBuilder();
			sb.append(node.data).append('(');
			TreeNode.LinkedListNode cur = node.headChild;
			while (cur != null) {
				sb.append(toString(cur.child));
				if (cur.next != null) {
					sb.append(',');
				}
				cur = cur.next;
			}
			result = sb.append(')').toString();
		}
		return result;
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
		int count = 0;
		if (node != null) {
			count = 1; // this node
			// walk the linked list of children, recursing into each one
			TreeNode.LinkedListNode cur = node.headChild;
			while (cur != null) {
				count += countNodes(cur.child);
				cur = cur.next;
			}
		}
		return count;
	}
	/*
	 * This method should find and return the largest int stored by any of the
	 * TreeNodes in the tree. If the tree is empty it should throw a
	 * NoSuchElementException.
	 */
	public int findMaxValue() {
		if (root == null) {
			throw new NoSuchElementException("tree is empty");
		}
		return findMaxValue(root);
	}

	private int findMaxValue(TreeNode node) {
		int max = node.data;
		TreeNode.LinkedListNode cur = node.headChild;
		while (cur != null) {
			int childMax = findMaxValue(cur.child);
			max = (childMax > max) ? childMax : max;
			cur = cur.next;
		}
		return max;
	}

	/*
	 * This method should "invert" the tree. To invert the tree means to reverse
	 * the order of the children of every TreeNode, so for a TreeNode
	 * with children 1 -> 5 -> 4, after calling this method the children would be
	 * 4 -> 5 -> 1. Your method should not create any new nodes.
	 */
	public void invertTree() {
		invertTree(root);
	}

	private void invertTree(TreeNode node) {
		if (node != null) {
			// reverse this node's list of children in place (no new nodes)...
			TreeNode.LinkedListNode prev = null;
			TreeNode.LinkedListNode cur = node.headChild;
			while (cur != null) {
				TreeNode.LinkedListNode next = cur.next;
				cur.next = prev;
				prev = cur;
				// ...and invert each child's own subtree while we pass over it
				invertTree(cur.child);
				cur = next;
			}
			node.headChild = prev;
		}
	}

}
