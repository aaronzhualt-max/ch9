public class Longest {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java Longest <word> [word ...]");
            return;
        }

        String longest = args[0];
        String firstAlpha = args[0];

        for (int i = 1; i < args.length; i++) {
            String word = args[i];
            if (word.length() > longest.length()) {
                longest = word;
            }
            if (word.compareTo(firstAlpha) < 0) {
                firstAlpha = word;
            }
        }

        System.out.println("Longest: " + longest + " (" + longest.length() + " letters)");
        System.out.println("First alphabetically: " + firstAlpha);
    }
}
