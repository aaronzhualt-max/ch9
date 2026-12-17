public class Calc {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Usage: java Calc <add|mult|max|min> <numbers>");
            return;
        }

        String op = args[0];
        if (!op.equals("add") && !op.equals("mult") && !op.equals("max") && !op.equals("min")) {
            System.err.println("Unknown operation: " + op);
            return;
        }

        long result;
        if (op.equals("add")) {
            result = 0;
        } else if (op.equals("mult")) {
            result = 1;
        } else {
            result = Integer.parseInt(args[1]);
        }

        for (int i = 1; i < args.length; i++) {
            int value = Integer.parseInt(args[i]);
            if (op.equals("add")) {
                result += value;
            } else if (op.equals("mult")) {
                result *= value;
            } else if (op.equals("max")) {
                if (value > result) {
                    result = value;
                }
            } else if (op.equals("min")) {
                if (value < result) {
                    result = value;
                }
            }
        }

        System.out.println(result);
    }
}
