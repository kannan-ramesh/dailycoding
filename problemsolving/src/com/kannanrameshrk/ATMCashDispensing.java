package com.kannanrameshrk;

public class ATMCashDispensing {

    public static void main(String[] args) {
        int amount = 2800;
        int[] denoms = {2000, 500, 200, 100};
        int[][] stock = {{2000,1},{500,3},{200,1},{100,5}};

        int[][] result = dispense(amount, denoms, stock);

        for (int[] r : result) {
            System.out.println("[" + r[0] + "," + r[1] + "]");
        }
    }

    private static int[][] dispense(int amount, int[] denoms, int[][] stock) {
        int[][] used = new int[denoms.length][2];

        for (int i = 0; i < denoms.length; i++) {
            int denom = denoms[i];
            int available = stock[i][1];

            int maxNotesPossible = amount / denom;     // how many required
            int notesToGive = Math.min(maxNotesPossible, available);

            used[i][0] = denom;
            used[i][1] = notesToGive;

            amount -= notesToGive * denom;
        }

        return used;
    }
}

