package edu.grinnell.csc207.agents;

import java.util.Arrays;
import java.util.Scanner;

public class Environment {

    public static final int UP = 0;
    public static final int DOWN = 1;
    public static final int LEFT = 2;
    public static final int RIGHT = 3;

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
    
    public void moveUp() {
        if (boxTopLeftRow > 0) { 
            boxTopLeftRow--; 
            moveCount++; 
        }
    }

    public void moveLeft() {
        if (boxTopLeftCol > 0) { 
            boxTopLeftCol--; 
            moveCount++; 
        }
    }

    public void moveRight() {
        if (boxTopLeftCol + BOX_WIDTH < M) { 
            boxTopLeftCol++; 
            moveCount++; }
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

        // agents under
        Agent[] agents = new Agent[6];
        for (int i=0; i < agents.length; i++){
            agents[i] = new Agent(0);
        }
        
        // agents by
        Agent[] agentsB = new Agent[10];
        for (int i=0; i < agentsB.length; i++){
            agentsB[i] = new Agent(1);
        }

        // remaining agents, one agent's decision mechanism used for all agents
        Agent agentR = new Agent(2);

        while (!env.isAtGoal()) {
            int[] votes = new int[4]; // 0=UP,1=DOWN,2=LEFT,3=RIGHT

            // Counters to print the distribution of votes over types of agents
            int[] underVotes = new int[4];
            int[] byVotes = new int[4];
            int[] remainingVotes = new int[4];

            // Vote of agents under the box
            for (Agent agent : agents) {
                int action = agent.chooseAction(true);
                votes[action]++;
                underVotes[action]++;
            }
            
            // num of agents who are by the object
            int byAgentsNum = 10;

            // touching the bottom
            if (env.boxTopLeftRow + BOX_HEIGHT == N) {
                byAgentsNum -= 3;
            }
            // touching the top
            if (env.boxTopLeftRow == 0) { 
                byAgentsNum -= 3;
            }
            //touching the left
            if (env.boxTopLeftCol > 0) { 
                byAgentsNum -= 2;
            }
            //touching the right
            if (env.boxTopLeftCol + BOX_WIDTH < M) {
                byAgentsNum -= 2;
            }

            // Vote of agents by the object
            for (int i = 0; i < byAgentsNum; i++) {
                int action = agentsB[i].chooseAction(true);
                votes[action]++;
                byVotes[action]++;
            }

            // the array containing the votes of all agents,
            // including those that do not influence the movement of the box
            // the votes array is used for the actual movement
            int[] votesOfAll = Arrays.copyOf(votes, votes.length);

            // Vote of remaining agents
            int remainingAgentsNum = 49 - byAgentsNum - 6;
            for (int i=0; i < remainingAgentsNum; i++) {
                int action = agentR.chooseAction(true);
                votesOfAll[action]++;
                remainingVotes[action]++;
            }

            int maxVotes = 0;
            int chosenAction = 0;

            for (int i = 0; i < votes.length; i++) {
                if (votes[i] > maxVotes) {
                    maxVotes = votes[i];
                    chosenAction = i;
                }
            }

            if (chosenAction == UP) {
                env.moveUp();
            } else if (chosenAction == DOWN) {
                env.moveDown();
            } else if (chosenAction == LEFT) {
                env.moveLeft();
            } else if (chosenAction == RIGHT) {
                env.moveRight();
            }
            
            env.printState();
            System.out.println(
                "Votes by all agents: " + 
                "UP - "+ votesOfAll[0] +
                "; DOWN - "+ votesOfAll[1] +
                "; LEFT - "+ votesOfAll[2] +
                "; RIGHT - "+ votesOfAll[3]
            );

            System.out.println(
                "Votes by category:\n" +
                "UNDER: " +  
                "UP - "+ underVotes[0] +
                "; DOWN - "+ underVotes[1] +
                "; LEFT - "+ underVotes[2] +
                "; RIGHT - "+ underVotes[3]
            );

            System.out.println(
                "BY: " +  
                "UP - "+ byVotes[0] +
                "; DOWN - "+ byVotes[1] +
                "; LEFT - "+ byVotes[2] +
                "; RIGHT - "+ byVotes[3]
            );

            System.out.println(
                "REMAINING: " +  
                "UP - "+ remainingVotes[0] +
                "; DOWN - "+ remainingVotes[1] +
                "; LEFT - "+ remainingVotes[2] +
                "; RIGHT - "+ remainingVotes[3]
            );

        System.out.println(" The box has reached the goal state!");
        System.out.println("It took you " + env.getMoveCount() + " moves to reach the goal!");
        System.out.println("Final position: Row " + env.boxTopLeftRow + ", Col " + env.boxTopLeftCol);
        System.out.println();

        scanner.close();
    }
}
}