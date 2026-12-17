public class Stats {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java Stats <int> [int ...]");
            return;
        }

        int first = Integer.parseInt(args[0]);
        int count = args.length;
        long sum = first;
        int min = first;
        int max = first;

        for (int i = 1; i < args.length; i++) {
            int value = Integer.parseInt(args[i]);
            sum += value;
            if (value < min) {
                min = value;
            }
            if (value > max) {
                max = value;
            }
        }

        double average = (double) sum / count;

        System.out.println("Count: " + count);
        System.out.println("Sum: " + sum);
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
        System.out.printf("Average: %.2f%n", average);
    }
}
