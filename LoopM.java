import java.util.*;

public class LoopM {
    
    static class Loop {
        int times; // Number of iterations for this loop
        int currentIteration; // Current iteration of the loop
        Integer breakAt; // Iteration at which to break, null if no break condition
        Integer continueAt; // Iteration at which to continue, null if no continue condition

        public Loop(int times) {
            this.times = times;
            this.currentIteration = 0;
            this.breakAt = null;
            this.continueAt = null;
        }
    }
    
    public static void executeCommands(List<String> commands) {
        List<String> output = new ArrayList<>(); // Store the output messages
        Stack<Loop> loopStack = new Stack<>(); // Stack to handle nested loops
        int lineNum = 0; // Track the line number (command index)
        
        while (lineNum < commands.size()) {
            String command = commands.get(lineNum);
            
            if (command.startsWith("for")) {
                // Start a new loop, extract the number of iterations
                int numIterations = Integer.parseInt(command.split(" ")[1]);
                loopStack.push(new Loop(numIterations));
                lineNum++;
            } 
            else if (command.equals("do")) {
                // Just move to the next line
                lineNum++;
            } 
            else if (command.equals("done")) {
                // End the current loop, pop it from the stack
                loopStack.pop();
                lineNum++;
            } 
            else if (command.startsWith("print")) {
                // Print the statement inside the quotes
                String message = command.split("\"")[1];
                output.add(message);
                lineNum++;
            } 
            else if (command.startsWith("continue")) {
                // Set the continue condition
                int N = Integer.parseInt(command.split(" ")[1]);
                if (!loopStack.isEmpty()) {
                    loopStack.peek().continueAt = N;
                }
                lineNum++;
            } 
            else if (command.startsWith("break")) {
                // Set the break condition
                int N = Integer.parseInt(command.split(" ")[1]);
                if (!loopStack.isEmpty()) {
                    loopStack.peek().breakAt = N;
                }
                lineNum++;
            }

            // Process the loops: check the iterations and handle break/continue
            if (!loopStack.isEmpty()) {
                Loop currentLoop = loopStack.peek();
                currentLoop.currentIteration++;
                
                // Check for continue condition
                if (currentLoop.continueAt != null && currentLoop.continueAt == currentLoop.currentIteration) {
                    currentLoop.continueAt = null; // Reset continue condition
                    lineNum++; // Skip the rest of the current loop iteration
                    continue; // Skip to the next iteration
                }
                
                // Check for break condition
                if (currentLoop.breakAt != null && currentLoop.breakAt == currentLoop.currentIteration) {
                    loopStack.pop(); // Exit the current loop
                    lineNum++; // Continue after the break
                    continue; // Skip the current iteration and exit the loop
                }
            }
        }

        // Print the final output
        for (String line : output) {
            System.out.println(line);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Read number of commands
        int N = Integer.parseInt(scanner.nextLine());
        List<String> commands = new ArrayList<>();
        
        // Read each command
        for (int i = 0; i < N; i++) {
            commands.add(scanner.nextLine());
        }

        // Execute the commands and output the result
        executeCommands(commands);
        
        scanner.close();
    }
}
