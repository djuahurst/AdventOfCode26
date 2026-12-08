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
	}

}
