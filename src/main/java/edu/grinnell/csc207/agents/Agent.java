package edu.grinnell.csc207.agents;
import java.util.Random;
import java.util.ArrayList;

public class Agent{
    // list of the 6 boxes the box occupies
    int currentPos;
    int points;
    int numMoves;
    int agentType;
    // 0 - under the agent
    // 1 - by the agent
    // 2 - not by or under the agent

    public Agent(int startPos, int agentType) {
        this.agentType = agentType;
        currentPos = startPos;
        points = 0;
        numMoves = 0;
    }

    public int pickDirection(){
        Random random = new Random();
        int randomNum = random.nextInt(0,10);
        int randomDir = -1;
        if(randomNum == 0 || randomNum == 1) {
            //up
            randomDir = 0;
        } else if(randomNum == 2 || randomNum == 3 || randomNum == 4) {
            //down
            randomDir = 1;
        } else if (randomNum == 5 || randomNum == 6) {
            //left
            randomDir = 2;
        } else { 
            //right
            randomDir = 3;
        }
        return randomDir;
    }

    public int canMove(ArrayList<String> environment, int dir) {
        // <TO DO>
        // returns -1 if the move is possible, if not returns the direction
        return 0;
    }

    public void move(ArrayList<String> environment) {

        int dir = pickDirection();
        int canmove = canMove(environment, dir);
        
        while (canmove == -1) {
            dir = pickDirection();
            canmove = canMove(environment, dir);
        }

        currentPos = canmove;

        // set the current location of the object in the environment after the movoement
        // <TO DO>
    }
}
    
