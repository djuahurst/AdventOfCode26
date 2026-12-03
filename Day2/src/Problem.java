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
	public static void main(String[] args) {
		String inputPath = "input.txt";
		char startChar = 'r';
		int totalDist=0;
		try(BufferedReader reader = new BufferedReader(new FileReader(inputPath))) {
			int character;
			while((character=reader.read())!= -1) {
				totalDist += findDist(startChar,(char)character);
				startChar = (char)character;
			}
		} catch(FileNotFoundException e) {
			System.out.println("File Not Found.");
		} catch(IOException e) {
			System.out.println("IOexception");
		}
		System.out.println(totalDist);
	}
	
	public static int findDist(char start, char end){
		char[] directions = {'r','o','y','g','b','v'};
		int startnum = 0;
		int endnum = 0;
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
}
