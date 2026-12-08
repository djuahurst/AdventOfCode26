import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.DecimalFormat;
import java.io.FileNotFoundException;


public class Forest {
	private int row = 0;
	private int column = 0;
	private char[][] forest;
	private String inputPath = "";
	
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
	
	//return the total columns in the 2d array
	public int getCols() {
		return forest[0].length;
	}


}
