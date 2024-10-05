
public class MyAVLTreeTest {
	public static void main(String[] args) {
		MyAVLTree<Integer, Integer> map = new MyAVLTree<>();
		
		map.put(3,3); map.put(4,4); map.put(45,45); map.put(21,21); map.put(92,92); map.put(12,12);
		
		//map.put(10, 10);     // Needs LR rotation at node 20.
		printInOrder(map);

		System.out.println("After LR rotation at node 25");
		printBalanceFactor(map);
		
		for (MyAVLTree.Node I :  map) {
			System.out.println(I.toString());
		}
	}

	private static void printInOrder(MyAVLTree<Integer, Integer> map) {
		for(MyAVLTree.Node node: map) {
			System.out.print(node.getKey().toString() + " ");
		}
		System.out.println();
	}
	
	private static void printBalanceFactor(MyAVLTree<Integer, Integer> map) {
		int minHeight = 1;
		for(MyAVLTree.Node node: map) {
			if (node.getHeight() == 0) {
				minHeight = 0;
				break;
			}
		}
		
		System.out.println("\nNode\tHeight\tBalance Factor\tLeftChild\tRightChild");
		for(MyAVLTree.Node node: map) {
			if (minHeight == 1) {
				System.out.println(node.getKey().toString() + "\t" + node.getHeight() + "\t"
					+ ((node.getRight() != null ? node.getRight().getHeight() : 0) 
							- (node.getLeft() != null ? node.getLeft().getHeight() : 0)) 
								+ "\t\t" + (node.getLeft() != null ? node.getLeft().getKey().toString() : "null") 
										+ "\t\t" + (node.getRight() != null ? node.getRight().getKey().toString() : "null"));
			}
			else {
				System.out.println(node.getKey().toString() + "\t" + node.getHeight() + "\t"
						+ ((node.getRight() != null ? node.getRight().getHeight() + 1 : 0) 
								- (node.getLeft() != null ? node.getLeft().getHeight() + 1 : 0))
								+ "\t\t" + (node.getLeft() != null ? node.getLeft().getKey().toString() : "null") 
								+ "\t\t" + (node.getRight() != null ? node.getRight().getKey().toString() : "null"));
			}
		}
		System.out.println();
	}
}
