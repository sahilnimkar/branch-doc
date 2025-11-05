import java.time.LocalTime;

public class HelloWorld {
    public static void main(String[] args) {
        // pick a soft greeting based on the time of day
        int hour = LocalTime.now().getHour();
        String greeting;

        if (hour < 12) {
            greeting = "Good Morning ☀️";
        } else if (hour < 18) {
            greeting = "Good Afternoon 🌤️";
        } else {
            greeting = "Good Evening 🌙";
        }

        // use ANSI color for luxury gold & teal gradient vibe
        String gold = "\u001B[33m";    // gold
        String teal = "\u001B[36m";    // teal
        String reset = "\u001B[0m";    // reset color

        // a classy divider
        String divider = "═══════════════════════════════════════";

        System.out.println();
        System.out.println(gold + divider + reset);
        System.out.println(teal + "         Welcome to the Branch-Doc" + reset);
        System.out.println(gold + "        Crafted by Sahil Nimkar ✨" + reset);
        System.out.println(gold + divider + reset);
        System.out.println();
        System.out.println(teal + greeting + reset);
        System.out.println("This environment feels calm and elegant 🕊️");
        System.out.println("Your DevOps journey begins here 🚀");
        System.out.println();
	System.out.println("This from Branch-1");
	System.out.println("This from Branch-2");

    }
}
