import java.util.*;

public class LoopM {
    
    static class Loopm {
        int numTimes;
        int currentIter;
        int continueAt;
        int breakAt;
        
        public Loop(int numTimes) {
            this.numTimes = numTimes;
            this.currentIter = 0;
            this.continueAt = -1;
            this.breakAt = -1;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Read number of commands
        int n = Integer.parseInt(scanner.nextLine());
        List<String> commands = new ArrayList<>();
        
        // Read the commands
        for (int i = 0; i < n; i++) {
            commands.add(scanner.nextLine().trim());
        }

        // List to store the results from print statements
        List<String> results = new ArrayList<>();
        
        // Stack to manage loops
        Stack<Loop> loopStack = new Stack<>();
        
        int index = 0;
        
        while (index < commands.size()) {
            String command = commands.get(index);
            
            // Processing "for X times"
            if (command.startsWith("for")) {
                int numTimes = Integer.parseInt(command.split(" ")[1]);
                loopStack.push(new Loop(numTimes));
                index++;
                continue;
            }

            // Processing "do" (beginning of loop body)
            if (command.equals("do")) {
                index++;
                continue;
            }

            // Processing "done" (end of loop)
            if (command.equals("done")) {
                loopStack.pop();  // Exit the current loop
                index++;
                continue;
            }

            // Processing "print"
            if (command.startsWith("print")) {
                String output = command.split("\"")[1];
                results.add(output);
                index++;
                continue;
            }

            // Processing "continue X"
            if (command.startsWith("continue")) {
                int N = Integer.parseInt(command.split(" ")[1]);
                if (!loopStack.isEmpty() && loopStack.peek().currentIter == N) {
                    loopStack.peek().continueAt = N;
                }
                index++;
                continue;
            }

            // Processing "break X"
            if (command.startsWith("break")) {
                int N = Integer.parseInt(command.split(" ")[1]);
                if (!loopStack.isEmpty() && loopStack.peek().currentIter == N) {
                    loopStack.peek().breakAt = N;
                }
                index++;
                continue;
            }

            // Handling loop control (break, continue, etc.)
            if (!loopStack.isEmpty()) {
                Loop currentLoop = loopStack.peek();
                currentLoop.currentIter++;

                // If the break condition matches, exit the loop
                if (currentLoop.breakAt == currentLoop.currentIter) {
                    loopStack.pop();
                    index++;
                    continue;
                }

                // If the continue condition matches, skip to the next iteration
                if (currentLoop.continueAt == currentLoop.currentIter) {
                    currentLoop.continueAt = -1; // Reset the continue condition
                    index++;
                    continue;
                }
            }

            index++;
        }

        // Output the results
        for (String result : results) {
            System.out.println(result);
        }

        scanner.close();
    }
}
