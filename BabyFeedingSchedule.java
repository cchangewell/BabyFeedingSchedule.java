import java.util.Scanner;

public class BabyFeedingSchedule {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("================================================");
        System.out.println("         BABY FEEDING SCHEDULE CALCULATOR");
        System.out.println("================================================\n");
        
        // Constants for the program
        final double CUP_CAPACITY = 0.5; // Half liter per cup
        final int PORRIDGE_INTERVAL = 45; // minutes between porridge feeds
        final int MILK_INTERVAL = 30;     // minutes between milk feeds
        
        // Available quantities (in liters)
        final double PORRIDGE_AVAILABLE = 2.0; // 2 liters of porridge
        final double MILK_AVAILABLE = 2.0;     // 2 liters of milk
        
        System.out.println("FEEDING PARAMETERS:");
        System.out.println("• Cup Capacity: " + CUP_CAPACITY + " liters");
        System.out.println("• Porridge Feeding Interval: " + PORRIDGE_INTERVAL + " minutes");
        System.out.println("• Milk Feeding Interval: " + MILK_INTERVAL + " minutes");
        System.out.println("• Available Porridge: " + PORRIDGE_AVAILABLE + " liters");
        System.out.println("• Available Milk: " + MILK_AVAILABLE + " liters");
        System.out.println("================================================\n");
        
        // Calculate number of feeds for each type
        int porridgeFeeds = (int) (PORRIDGE_AVAILABLE / CUP_CAPACITY);
        int milkFeeds = (int) (MILK_AVAILABLE / CUP_CAPACITY);
        
        System.out.println("CALCULATED FEEDS:");
        System.out.println("• Porridge Feeds: " + porridgeFeeds + " feeds (" + 
                          PORRIDGE_AVAILABLE + "L / " + CUP_CAPACITY + "L per feed)");
        System.out.println("• Milk Feeds: " + milkFeeds + " feeds (" + 
                          MILK_AVAILABLE + "L / " + CUP_CAPACITY + "L per feed)");
        
        // Calculate total time for each type
        int totalPorridgeTime = (porridgeFeeds - 1) * PORRIDGE_INTERVAL;
        int totalMilkTime = (milkFeeds - 1) * MILK_INTERVAL;
        
        System.out.println("\nTIME CALCULATIONS:");
        System.out.println("• Total Porridge Time: (" + porridgeFeeds + " - 1) × " + 
                          PORRIDGE_INTERVAL + " = " + totalPorridgeTime + " minutes");
        System.out.println("• Total Milk Time: (" + milkFeeds + " - 1) × " + 
                          MILK_INTERVAL + " = " + totalMilkTime + " minutes");
        
        // Determine the longer feeding schedule
        int totalTime = Math.max(totalPorridgeTime, totalMilkTime);
        
        String longerSchedule;
        if (totalPorridgeTime > totalMilkTime) {
            longerSchedule = "PORRIDGE";
        } else if (totalMilkTime > totalPorridgeTime) {
            longerSchedule = "MILK";
        } else {
            longerSchedule = "BOTH (equal time)";
        }
        
        // Display final results
        System.out.println("\n" + "=".repeat(50));
        System.out.println("FINAL RESULTS");
        System.out.println("=".repeat(50));
        System.out.println("Total time to finish both porridge and milk: " + 
                          totalTime + " minutes");
        
        // Convert to hours and minutes
        int hours = totalTime / 60;
        int minutes = totalTime % 60;
        
        System.out.println("Equivalent to: " + hours + " hours and " + minutes + " minutes");
        System.out.println("Limiting factor: " + longerSchedule + " feeding schedule");
        
        // Detailed feeding schedule
        System.out.println("\n" + "=".repeat(50));
        System.out.println("DETAILED FEEDING SCHEDULE");
        System.out.println("=".repeat(50));
        
        System.out.println("\nPORRIDGE SCHEDULE:");
        for (int i = 0; i < porridgeFeeds; i++) {
            int feedTime = i * PORRIDGE_INTERVAL;
            int feedHours = feedTime / 60;
            int feedMinutes = feedTime % 60;
            System.out.printf("Feed %d: %02d:%02d hours%n", 
                            i + 1, feedHours, feedMinutes);
        }
        
        System.out.println("\nMILK SCHEDULE:");
        for (int i = 0; i < milkFeeds; i++) {
            int feedTime = i * MILK_INTERVAL;
            int feedHours = feedTime / 60;
            int feedMinutes = feedTime % 60;
            System.out.printf("Feed %d: %02d:%02d hours%n", 
                            i + 1, feedHours, feedMinutes);
        }
        
        scanner.close();
    }
}