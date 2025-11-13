package time;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class QlockTwoBasic {
    private static final DateTimeFormatter HH_MM = DateTimeFormatter.ofPattern("HH:mm");

    public static void main(String[] args) throws InterruptedException {
    	
    
    	
        String lastShown = "";
        while (true) {
            LocalTime now = LocalTime.now();               // get current time
            String current = LocalTime.now().format(HH_MM);
            String phrase = TimeToWords.wordsFor(now.getHour(), now.getMinute());


            // only print when the minute changes
            if (!current.equals(lastShown)) {
                clearConsolePortable();
                System.out.println("IT IS " + current);
                System.out.println(phrase);
                lastShown = current;
            }
            Thread.sleep(500);
        }
    }

    private static void clearConsolePortable() {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            System.out.println("\n".repeat(40));
        }
    
        System.out.println("QLOCKTWO - Time Retrieval & Basics");
        System.out.println("by Ali Lejdaini");
        System.out.println("-----------------------------");
        
    }
}
