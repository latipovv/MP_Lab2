package Enums;

public class SeasonExample {
    // Define enum
    enum Season {
        SPRING,
        SUMMER,
        AUTUMN,
        WINTER
    }

    // Method to recommend activity
    public static String recommendActivity(Season currentSeason) {
        switch (currentSeason) {
            case SPRING: return "Plant flowers";
            case SUMMER: return "Go to the beach";
            case AUTUMN: return "Rake leaves";
            case WINTER: return "Build a snowman";
            default: return "Rest";
        }
    }

    // Main method
    public static void main(String[] args) {
        Season now = Season.AUTUMN;
        System.out.println("It’s autumn! Let’s: " + recommendActivity(now));
    }
}
