import java.util.*;

public class LoopMaster {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read number of commands
        int N = Integer.parseInt(sc.nextLine().trim());
        
        // List to store the output
        List<String> output = new ArrayList<>();
        
        // Stack to store loop iteration counts
        Stack<Integer> loopStack = new Stack<>();
        
        // Process commands
        List<String> commands = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            commands.add(sc.nextLine().trim());
        }
        
        // Iteration counts for each loop
        Stack<Integer> iterationCountStack = new Stack<>();
        
        // Parse and execute commands
        int currentIndex = 0;
        
        while (currentIndex < N) {
            String command = commands.get(currentIndex);

            // Process "for X times"
            if (command.startsWith("for")) {
                int times = Integer.parseInt(command.split(" ")[1]);
                loopStack.push(times);  // Push the number of iterations to the stack
                iterationCountStack.push(0);  // Initialize iteration counter for this loop
            } 
            // Process loop body start "do"
            else if (command.equals("do")) {
                // Do nothing for "do", just skip to next command
            }
            // Process loop body end "done"
            else if (command.equals("done")) {
                loopStack.pop();  // Pop the current loop
                iterationCountStack.pop();  // Pop the iteration counter for this loop
            }
            // Process "continue N"
            else if (command.startsWith("continue")) {
                int continueAt = Integer.parseInt(command.split(" ")[1]);
                int currentIteration = iterationCountStack.peek();
                if (currentIteration == continueAt) {
                    // Skip to next iteration of the current loop
                    iterationCountStack.push(currentIteration + 1);  // Increment the loop counter
                    continue;  // Skip the current iteration
                }
            }
            // Process "break N"
            else if (command.startsWith("break")) {
                int breakAt = Integer.parseInt(command.split(" ")[1]);
                int currentIteration = iterationCountStack.peek();
                if (currentIteration == breakAt) {
                    // Break the loop at the specified iteration
                    loopStack.pop();  // End the current loop
                    iterationCountStack.pop();  // End the iteration for this loop
                    continue;  // Move to next command
                }
            }
            // Process print statement "print X"
            else if (command.startsWith("print")) {
                String message = command.split("\"")[1];  // Extract the message between quotes
                output.add(message);
            }
            
            // Increment loop iteration count
            if (!loopStack.isEmpty()) {
                int currentIteration = iterationCountStack.peek();
                iterationCountStack.push(currentIteration + 1);  // Increment iteration count for the current loop
            }
            
            currentIndex++;
        }

        // Print the results at the end
        for (String msg : output) {
            System.out.println(msg);
        }

        sc.close();
    }
}
