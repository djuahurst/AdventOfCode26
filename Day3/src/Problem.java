/**
 * Developed by Vishesh Sharma
 * Advent of Code Day 3
 * NO AI
 */
public class Problem {
	public static void main(String[] args) {
		int numOfSquares = 0;
		Forest forest = new Forest("input.txt");
		System.out.println("The rows in forest is: " + forest.getRows());
		System.out.println("The columns in forest is: " + forest.getCols());
		forest.fillForest();
		
		Point currentTree = new Point();
		
		for(int i=0;i<forest.getRows();i++) {
			for(int j=0; j<forest.getCols();j++) {
				if(forest.isTree(i, j) ) {
					currentTree.setRow(i);
					currentTree.setCol(j);
					if(forest.treeAfter(currentTree)) {
						int treesLeft = forest.treeInRowAfterCurrentTree(i, j);
						while(treesLeft>0) {
							//find the tree's coord.
							Point closestTree = forest.findClosestTree(currentTree);
							if(closestTree.getRow() != -1) {
								//find the distance
								int distance = closestTree.getCol() - currentTree.getCol();
								//is there a tree that many columns down? 
								if(forest.isTree(currentTree.getRow()+distance, currentTree.getCol()) && forest.isTree(closestTree.getRow()+distance, closestTree.getCol())){
									numOfSquares += 1;
								};
							}
							treesLeft-=1;
						}
					}
				}
			}
		}
		
		System.out.println("The number of trees in this forest is: " + forest.numOfTrees());
		System.out.println("The tree coordinates are: ");
		//forest.displayTreeCoords();
		System.out.println(numOfSquares);
	}
}
