package edu.grinnell.csc207.agents;

import java.util.Random;

/**
 * Simple Agent model for the simulation.
 *
 * agentType: 0 = under, 1 = by, 2 = others
 */
public class Agent {

    public static final int UP = 0;
    public static final int DOWN = 1;
    public static final int LEFT = 2;
    public static final int RIGHT = 3;

    private final int agentType;
    private final Random rand = new Random();

    public Agent(int agentType) {
        this.agentType = agentType;
    }

    public int getAgentType() {
        return agentType;
    }

    /**
     * Choose an action for this agent. In fastMode: agents of type UNDER always
     * choose DOWN. Otherwise: choose with a small bias (kept from original
     * probabilities): up: 20%, down: 30%, left: 20%, right: 30%.
     */
    public int chooseAction(boolean fastMode) {
        if (fastMode && agentType == 0) {
            return DOWN;
        }

        int r = rand.nextInt(10); // 0..9
        if (r <= 1) { // 0,1 -> up (20%)
            return UP;
        } else if (r <= 4) { // 2,3,4 -> down (30%)
            return DOWN;
        } else if (r <= 6) { // 5,6 -> left (20%)
            return LEFT;
        } else { // 7,8,9 -> right (30%)
            return RIGHT;
        }
    }
}
