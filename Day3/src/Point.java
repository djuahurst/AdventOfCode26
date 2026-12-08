public class Point {
	private int row;
	private int col;
	
	public Point(){
		this.row = 0;
		this.col = 0;
	}
	
	public Point(int x, int y) {
		this.row = x;
		this.col = y;
	}
	
	public void setRow(int x) {
		this.row = x;
	}
	
	public void setCol(int y) {
		this.col = y;
	}
	
	public int getRow() {
		return this.row;
	}
	
	public int getCol() {
		return this.col;
	}
}
