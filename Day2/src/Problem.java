/**
 * Developed by Vishesh Sharma
 * No AI
 * Advent of Code Day 2
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

import java.util.Scanner;
//it works, now do it one by one for each character from input
public class Problem {
	static String newPath= "";
	static String inputPath = "input.txt";
	static RoboPath path = new RoboPath();
	static char startChar = 'r';
	public static void main(String[] args) {
		try(BufferedReader reader = new BufferedReader(new FileReader(inputPath))) {
			int character;
			while((character=reader.read())!= -1) {
				path.addToPath((char)character);
				path.addDistance(path.findDist(startChar,(char)character));				
				startChar = (char)character;
			}
		} catch(FileNotFoundException e) {
			System.out.println("File Not Found.");
		} catch(IOException e) {
			System.out.println("IOexception");
		}
		
		char next = path.nextChar();
		while(next!=' ') {
			searchString(path.displayPath(),next);
			next = path.nextChar(next);
		}
		
		
		//searchString("apricotsroots", 's');
		
		//if(searchString(path.displayPath(), 'r')==0);
		System.out.println(newPath);
		int totalDistNewPath = 0;
		//string = "abcdefghijk"
		for(int j=0;j<newPath.length()-1;j++) {
			totalDistNewPath += path.findDist(newPath.charAt(j),newPath.charAt(j+1));
		}
		System.out.println("The input is : " + path.displayPath().length() + " characters long.");
		System.out.println("The new path is :" + newPath.length() + " characters long.");
		totalDistNewPath += 6;
		System.out.println("The total distance travelled by the new path is : " + totalDistNewPath);
		
	}
	
	//recursive string and substring search method
	static int searchString(String search, char target) {
		//System.out.println("The new search string is: " + search);
		boolean targetFound = false;
			
		for(int i=0;i<search.length(); i++) {
			if(search.charAt(i)==target) {
				if(i!=search.length()-1) {
					newPath += search.charAt(i);
					//System.out.println("Not last char");
					//System.out.println(newPath);
					searchString(search.substring(i+1),target);
					return 0;
				} else {
					newPath += search.charAt(i);
					//System.out.println("last char");
				}	
			} else {
				//System.out.println(search.charAt(i) + " isn't the same as " + target);
			}
		} 
		
		if(targetFound == false){
			//System.out.println("Target char not found");
			return 0;
		}
	System.out.println("Nothing else executed");
		//stop conditions
		//if search isn't 0 letters. 
		//if letter isn't found
	return 0;
	}
}