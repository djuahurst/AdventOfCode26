import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.DecimalFormat;
import java.io.FileNotFoundException;
import java.util.ArrayList;


public class Forest {
	private int row = 0;
	private int column = 0;
	private char[][] forest;
	private String inputPath = "";
	private ArrayList<Point> trees = new ArrayList<>();
	
	//a constructor that takes the input file's path as a argument and fills the inputPath variable, as well as initializes the forest 2-d character array 
	public Forest(String inputPath) {
		this.inputPath = inputPath;
		//take the input, and fill the 2 dimensional array
		try(BufferedReader reader = new BufferedReader(new FileReader(inputPath))){
			String line;
			while((line = reader.readLine()) != null) {
				//assumes all lines are equal length
				column+=1;
				row = line.length();
			}
			
			forest = new char[row][column];
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("IOEXCEPTION");
		}
	}
	
	//Uses the input file to fill the 2 dimensional character array by the name of forest
	public void fillForest() {
		try(BufferedReader reader = new BufferedReader(new FileReader(inputPath))){
			String line;
			int rowCount = 0;
			while((line=reader.readLine())!=null) {
				for(int j=0;j<line.length();j++) {
					forest[rowCount][j] = line.charAt(j);
				}
				rowCount+=1;
			}
		} catch(IOException e) {
			System.out.println("something went wrong: " + e.getMessage());
		}	
	}
	
	//prints the forest array onto terminal
	public void displayForest() {
		DecimalFormat ft = new DecimalFormat("000");
		for(int i=0;i<forest.length;i++) {
			System.out.print(""+ft.format(i));
			for(char x : forest[i]) {
				System.out.print(x);
			}
			System.out.println();
		}
	}	
	
	public int numOfTrees() {
		int numberOfTrees = 0;
		for(int i=0;i<getRows();i++) {
			for(int j=0;j<getCols(); j++) {
				if(isTree(i, j)) {
					numberOfTrees+=1;
					trees.add(new Point(i,j));
				}
			}
		}
		return trees.size();
	}
	
	public void displayTreeCoords() {
		for(Point tree : trees) {
			System.out.println("(" + tree.getRow() + "," + tree.getCol() + ")");
		}
	}
	
	//takes a cell row and column and returns whether there is a tree there or not
	public boolean isTree(int row, int col) {
		if(forest[row][col]=='.'){
			return false;
		}
		//return if the cell at row x col has a tree or not
		return true;
	}
	
	//returns the total rows in the 2d array
	public int getRows() {
		return forest.length;
	}
			
	//return the total columns in the 2d array, specifically the number of cols in the first row
	public int getCols() {
		return forest[0].length;
	}
	
	public int getCols(int row) {
		return forest[row].length;
	}
	
	//look in a direction, report coordinates to the nearest tree
	public Point findClosestTree(Point treeCoords) {
		for(int i=treeCoords.getCol()+1;i<getCols(treeCoords.getRow());i++) {
			if(isTree(treeCoords.getRow(),i)) {
				return new Point(treeCoords.getRow(), i);
			}
		}
		return new Point(-1,-1);
	}
	
	//checks if there is a tree in the row of a given coordinate, after the tree's position
	public boolean treeAfter(Point treeCoords) {
		boolean tree = false;
		if(treeCoords.getCol()<140) {
			for(int i=treeCoords.getCol()+1;i<getCols(treeCoords.getRow());i++) {
				if(isTree(treeCoords.getRow(),i)) {
					tree = true;
				}
			}
		}
		if(tree) {
			return true;
		}
		return false;
	}
	
	//finds how many trees are there after a given coordinate
	public int treeInRowAfterCurrentTree(int row, int column) {
		int totalTrees = 0;
		for(int i=column+1;i<getCols(row);i++) {
			if(isTree(row, i)) {
				totalTrees+=1;
			}
		}
		return totalTrees;
	}
	
}
