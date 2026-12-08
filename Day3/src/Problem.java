/**
 * Developed by Vishesh Sharma
 * Advent of Code Day 3
 * NO AI
 */
public class Problem {
	public static void main(String[] args) {
		Forest forest = new Forest("input.txt");
		System.out.println("The rows in forest is" + forest.getRows());
		System.out.println("The columns in forest is: " + forest.getCols());
		forest.fillForest();
		System.out.println("Here is the forest: ");
		forest.displayForest();
		System.out.println("Is there a tree at (1,10): "+forest.isTree(0,9));
		System.out.println("Is there a tree at (4,27): "+forest.isTree(3,26));
		System.out.println("Is there a tree at (8,10): "+forest.isTree(7,9));
		System.out.println("Is there a tree at (11,3): "+forest.isTree(10,2));
		System.out.println("Is there a tree at (8,10): "+forest.isTree(16,20));
	}

}
