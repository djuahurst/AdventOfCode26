/**
 * Developed by Vishesh Sharma
 * No AI
 * Advent of Code 2026 - Problem 1. 
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.ArrayList;

public class Problem1 {
	public static void main(String[] args) {
	    String filepath = "input.txt";
	    HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
	    try(BufferedReader reader = new BufferedReader(new FileReader(filepath))){
	      String line;
	      while((line = reader.readLine()) != null){
	    	  if(line.equals("")) {
	    		  
	    	  } else{
	    		  int num = Integer.parseInt(line);
	    		  if(!map.containsKey(num)) {
	    			  map.put(num, 1);
	    		  } else {
	    			  map.replace(num, map.get(num)+1);
	    		  }
	    	  }
	      } 
		 }catch(FileNotFoundException e){
			 System.out.println("This file was not found at the path specified");
		 } catch(IOException e){
			 System.out.println("Something went wrong");
		 }
	    //most freq.
	    int first = 0;
	    int firstFreq = 0;
	    int second = 0;
	    int secondFreq = 0;
	    int third = 0;
	    int thirdFreq = 0;
	    
	    int last = 0;
	    int lastFreq = 100;
	    int secondLast = 0;
	    int secLasFreq = 100;
	    int thirdLast = 0;
	    int thiLasFreq = 100;
	    
	    for(int key : map.keySet()) {
	    	if(map.get(key)>=firstFreq) {
	    		third = second;
	    		thirdFreq = secondFreq;
	    		second = first;
	    		secondFreq = firstFreq;
	    		first = key;
	    		firstFreq = map.get(key);
	    	}
	    	if(map.get(key)<firstFreq && map.get(key)>=secondFreq) {
	    		third = second;
	    		thirdFreq = secondFreq;
	    		second = key;
	    		secondFreq = map.get(key);
	    	}
	    	if(map.get(key)<secondFreq && map.get(key)>=thirdFreq) {
	    		third = key;
	    		thirdFreq = map.get(key);
	    	}
	    }
	    
	    for(int key : map.keySet()) {
	    	if(map.get(key)<=lastFreq) {
	    		thirdLast = secondLast;
	    		thiLasFreq = secLasFreq;
	    		secondLast = last;
	    		secLasFreq = lastFreq;
	    		last = key;
	    		lastFreq = map.get(key);
	    	}
	    	if(map.get(key) > lastFreq && map.get(key)<=secLasFreq) {
	    		thirdLast = secondLast;
	    		thiLasFreq = secLasFreq;
	    		secondLast = key;
	    		secLasFreq = map.get(key);
	    	}
	    	if(map.get(key)>secLasFreq && map.get(key)<=thiLasFreq) {
	    		thirdLast = key;
	    		thiLasFreq = map.get(key);
	    	}
	    }
	    for(int key: map.keySet()){
	    	System.out.println(key + ":" + map.get(key)); 
	    }
	    
	    System.out.println(first);
	    System.out.println(second);
	    System.out.println(third);
	    System.out.println(first*second*third);
	    
	    System.out.println(last);
	    System.out.println(secondLast);
	    System.out.println(thirdLast);
	    System.out.println(last*secondLast*thirdLast);    
	}
}