package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

import trees.NotBinaryTree;

class NotBinaryTreeTest {

	// Builds:      1
	//           /  |  \
	//          2   3   4
	//         / \
	//        5   6
	// which prints as 1(2(5,6),3,4)
	private static NotBinaryTree sampleTree() {
		NotBinaryTree tree = new NotBinaryTree();
		tree.setRoot(1);
		tree.addChild(1, 2);
		tree.addChild(1, 3);
		tree.addChild(1, 4);
		tree.addChild(2, 5);
		tree.addChild(2, 6);
		return tree;
	}

	@Test
	void countNodes() {
		// empty tree
		assertEquals(0, new NotBinaryTree().countNodes());

		// just a root
		NotBinaryTree single = new NotBinaryTree();
		single.setRoot(7);
		assertEquals(1, single.countNodes());

		// root with children, some of which have children
		assertEquals(6, sampleTree().countNodes());

		// a chain, to make sure depth is counted too
		NotBinaryTree chain = new NotBinaryTree();
		chain.setRoot(1);
		chain.addChild(1, 2);
		chain.addChild(2, 3);
		chain.addChild(3, 4);
		assertEquals(4, chain.countNodes());

		// a node with many children
		NotBinaryTree wide = new NotBinaryTree();
		wide.setRoot(0);
		for (int i = 1; i <= 10; i++) {
			wide.addChild(0, i);
		}
		assertEquals(11, wide.countNodes());
	}

	@Test
	void findMaxValue() {
		// max is the root
		NotBinaryTree rootMax = new NotBinaryTree();
		rootMax.setRoot(100);
		rootMax.addChild(100, 5);
		rootMax.addChild(100, 7);
		assertEquals(100, rootMax.findMaxValue());

		// single node
		NotBinaryTree single = new NotBinaryTree();
		single.setRoot(-3);
		assertEquals(-3, single.findMaxValue());

		// max is the last leaf of the whole tree
		assertEquals(6, sampleTree().findMaxValue());

		// max is deep in the first child's subtree, bigger than later siblings
		NotBinaryTree deep = new NotBinaryTree();
		deep.setRoot(1);
		deep.addChild(1, 2);
		deep.addChild(1, 3);
		deep.addChild(1, 4);
		deep.addChild(2, 5);
		deep.addChild(2, 9);
		assertEquals(9, deep.findMaxValue());

		// all negative (a default of 0 would be wrong)
		NotBinaryTree negatives = new NotBinaryTree();
		negatives.setRoot(-5);
		negatives.addChild(-5, -3);
		negatives.addChild(-5, -8);
		assertEquals(-3, negatives.findMaxValue());

		// empty tree has no max
		assertThrows(NoSuchElementException.class, () -> new NotBinaryTree().findMaxValue());
	}

	@Test
	void invertTree() {
		// empty tree: nothing happens
		NotBinaryTree empty = new NotBinaryTree();
		empty.invertTree();
		assertEquals("", empty.toString());

		// single node
		NotBinaryTree single = new NotBinaryTree();
		single.setRoot(7);
		single.invertTree();
		assertEquals("7", single.toString());

		// a node with one child doesn't change
		NotBinaryTree oneChild = new NotBinaryTree();
		oneChild.setRoot(1);
		oneChild.addChild(1, 2);
		oneChild.invertTree();
		assertEquals("1(2)", oneChild.toString());

		// children 1 -> 5 -> 4 become 4 -> 5 -> 1
		NotBinaryTree three = new NotBinaryTree();
		three.setRoot(0);
		three.addChild(0, 1);
		three.addChild(0, 5);
		three.addChild(0, 4);
		three.invertTree();
		assertEquals("0(4,5,1)", three.toString());

		// every level is inverted, not just the root
		NotBinaryTree tree = sampleTree();
		assertEquals("1(2(5,6),3,4)", tree.toString());
		tree.invertTree();
		assertEquals("1(4,3,2(6,5))", tree.toString());

		// the same nodes are still there
		assertEquals(6, tree.countNodes());

		// inverting twice gives back the original
		tree.invertTree();
		assertEquals("1(2(5,6),3,4)", tree.toString());
	}
}
