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
						Point closestTree = currentTree;
						while(treesLeft!=0) {
							//find the tree's coord.
							closestTree = forest.findClosestTree(closestTree);
							if(closestTree.getRow() != -1) {
								//find the distance
								int distance = closestTree.getCol() - currentTree.getCol();
								//is there a tree that many columns down? 
								if(currentTree.getRow()+distance < forest.getRows() && closestTree.getRow()+distance<forest.getRows()) {
									if(forest.isTree(currentTree.getRow()+distance, currentTree.getCol()) && forest.isTree(closestTree.getRow()+distance, closestTree.getCol())){
										numOfSquares += 1;
									};
								}
							}
							treesLeft = forest.treeInRowAfterCurrentTree(closestTree.getRow(),closestTree.getCol());
						}
					}
				}
			}
		}
		
		System.out.println("The number of trees in this forest is: " + forest.numOfTrees());
		//System.out.println("The tree coordinates are: ");
		//forest.displayTreeCoords();
		System.out.println("The number of squares are : "+numOfSquares);
		
		//checking findClosestTree() 
		/*System.out.println("is there a tree after (7,9): (" + forest.findClosestTree(new Point(7,9)).getRow() + "," + forest.findClosestTree(new Point(7,9)).getCol() + ")");
		System.out.println("is there a tree after (62,110): (" + forest.findClosestTree(new Point(62,110)).getRow() + "," + forest.findClosestTree(new Point(62,110)).getCol() + ")");
		System.out.println("is there a tree after (93,53): (" + forest.findClosestTree(new Point(93,53)).getRow() + "," + forest.findClosestTree(new Point(93,53)).getCol() + ")");
		System.out.println("is there a tree after (15,140): (" + forest.findClosestTree(new Point(15,140)).getRow() + "," + forest.findClosestTree(new Point(15,140)).getCol() + ")");*/
		
		//checking treeAfter method
		/*System.out.println("is there a tree after (7,9): " + forest.treeAfter(new Point(7,9)));
		System.out.println("is there a tree after (62,110): " + forest.treeAfter(new Point(62,110)));
		System.out.println("is there a tree after (93,53): " + forest.treeAfter(new Point(93,53)));
		System.out.println("is there a tree after (15,140): " + forest.treeAfter(new Point(15,140)));*/
		
		//checking the treeInRowAfterCurrentTree method
		/*System.out.println("The number of trees after (7,9): " + forest.treeInRowAfterCurrentTree(7,9));
		System.out.println("The number of trees after (62,110): " + forest.treeInRowAfterCurrentTree(62,110));
		System.out.println("The number of trees after (93,53): " + forest.treeInRowAfterCurrentTree(93,53));
		System.out.println("The number of trees after (140,135): " + forest.treeInRowAfterCurrentTree(140,135));*/
		
	}
}
