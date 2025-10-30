public class addcmd {

    public static void main(String[] args) {
        // Convert the first argument to an int
        int num1 = Integer.parseInt(args[0]);
        // Convert the second argument to an int
        int num2 = Integer.parseInt(args[1]);

        // Add the numbers
        int sum = num1 + num2;

        // Print the result
        System.out.println("Sum: " + sum);
    }
}

