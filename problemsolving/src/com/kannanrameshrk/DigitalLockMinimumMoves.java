package com.kannanrameshrk;

public class DigitalLockMinimumMoves {

	public static void main(String[] args) {
		
		// Problem Statement:
			// Adigital lock has multiple dials (0–9).
			 //Each rotation (up or down) costs 1 move. Rotation is circular
		
		int[] current= {1,2,3,4};
		int[] target= {4,5,6,7};
		int moves=0;
		
		for(int i=0;i<current.length;i++) {
			int forward  = (target[i] - current[i] + 10) % 10;  // forward rotation
	        int backward = (current[i] - target[i] + 10) % 10;  // backward rotation
	            
	        moves += Math.min(forward, backward);
		}
		System.out.println(moves);
	}

}
