package edu.grinnell.csc207.agents;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Environment {

    public ArrayList<String> environment;
    
    public Environment() {
        environment = new ArrayList<>();
    }

    public void readEnvironment() throws IOException {

        File file = new File("env.txt");
        Scanner scanner = new Scanner(file);
        scanner.useDelimiter("");

        while(scanner.hasNext()) {
            String character = scanner.next();
            environment.add(character);
        }
        scanner.close();
    }

    public void printEnvironment() {
        for (int i = 0; i < environment.size(); i++) {
            System.out.printf(environment.get(i));
        }
    }

    public static void main(String[] args) throws IOException {
        Environment env = new Environment();

        ArrayList<Agent> agents = new ArrayList<>();

        env.readEnvironment();
        env.printEnvironment();

        // Initialize the object in the environment
        // <TO DO>

        // Move the object until it reaches its destination
        // <TO DO>
    }

}
