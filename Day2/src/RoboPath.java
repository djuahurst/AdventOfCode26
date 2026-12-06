
public class RoboPath {
	private String path;
	private int distance;
	private char[] directions = {'r','o','y','g','b','v'};
	private int startnum;
	private int endnum;
	
	public RoboPath(){
		path = "";
		distance = 0;
		startnum = 0;
		endnum = 0;
	}
	
	public void addToPath(char next) {
		path += next;
	}
	
	public void addDistance(int dist) {
		distance+=dist;
	}
	
	public int displayDistance() {
		return distance;
	}
	
	public String displayPath(){
		return path;
	}
	
	public int findDist(char start, char end){
		if(start==end) {
			return 6;
		} else{
			for(int i=0;i<directions.length;i++) {
				if(directions[i]==start) {
					startnum = i;
				}
				if(directions[i]==end) {
					endnum = i;
				}
			}
		}
		if(startnum>endnum) {
			return 6-(startnum-endnum);
		} 
		return endnum-startnum;
	}

	public char nextChar() {
		return 'r';
	}
	
	public char nextChar(char currentChar) {
		switch(currentChar) {
			case 'r': 
				return 'v';
			case 'v':
				return 'b';
			case 'b':
				return 'g';
			case 'g':
				return 'y';
			case 'y':
				return 'o';
			default:
				break;
		}
		return ' ';
	}
}
