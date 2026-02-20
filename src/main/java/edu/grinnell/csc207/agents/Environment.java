package edu.grinnell.csc207.agents;

import java.util.Scanner;

public class Environment {

    private static final int N = 7;
    private static final int M = 7;   // M
    private static final int BOX_WIDTH = 3;
    private static final int BOX_HEIGHT = 2;

    private int boxTopLeftRow;
    private int boxTopLeftCol;
    private int goalRow;
    private int goalCol;
    private int moveCount;

    public Environment(int startRow, int startCol, int goalRow, int goalCol) {
        this.boxTopLeftRow = startRow;
        this.boxTopLeftCol = startCol;
        this.goalRow = goalRow;
        this.goalCol = goalCol;
        this.moveCount = 0;
    }

    public void printState() {
        System.out.println("# of Moves:" + moveCount);
        System.out.println("Box top-left position: Row " + boxTopLeftRow + ", Col " + boxTopLeftCol);

        for (int row = 0; row < N; row++) {
            for (int col = 0; col < M; col++) {
                boolean isBox = (row >= boxTopLeftRow && row < boxTopLeftRow + BOX_HEIGHT
                        && col >= boxTopLeftCol && col < boxTopLeftCol + BOX_WIDTH);

                boolean isGoal = (row == goalRow && col == goalCol);

                boolean isPenalty = (col == 0 || col == M - 1);

                if (isBox) {
                    System.out.print("[B]");
                } else if (isGoal) {
                    System.out.print(" G ");
                } else if (isPenalty) {
                    System.out.print(" P ");
                } else {
                    System.out.print(" - ");
                }
            }
            System.out.println();
        }
    }

    public boolean isAtGoal() {
        return (boxTopLeftRow == goalRow && boxTopLeftCol == goalCol);
    }

    public void moveDown() {
        if (boxTopLeftRow + BOX_HEIGHT < N) {
            boxTopLeftRow++;
            moveCount++;
        }
    }

    public int getMoveCount() {
        return moveCount;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("  Multi-Agent Object Movement Simulator");
        System.out.println();

        int startRow = 0;
        int startCol = 2;
        int goalRow = 5;
        int goalCol = 2;

        Environment env = new Environment(startRow, startCol, goalRow, goalCol);

        System.out.println("Initial State:");
        System.out.println("Grid: " + N + "x" + M);
        System.out.println("Start: Row " + startRow + ", Col " + startCol);
        System.out.println("Goal: Row " + goalRow + ", Col " + goalCol);
        System.out.println(" Box size NxM: " + BOX_WIDTH + "x" + BOX_HEIGHT);
        System.out.println("Mode: Fast Mode");
        System.out.println();
        env.printState();

        System.out.println("\nPress Enter to reach the goal");
        scanner.nextLine();

        while (!env.isAtGoal()) {
            env.moveDown();
            env.printState();

        }

        System.out.println(" The box has reached the goal state!");
        System.out.println("It took you " + env.getMoveCount() + " moves to reach the goal!");
        System.out.println("Final position: Row " + env.boxTopLeftRow + ", Col " + env.boxTopLeftCol);
        System.out.println();

        scanner.close();
    }
}
