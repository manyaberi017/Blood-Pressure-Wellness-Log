import java.util.Scanner;

class WellnessRecord {
    int systolic;
    int diastolic;
    int pulse;
    double sleepHours;
    int waterGlasses;
    String mood;
    String date;

    WellnessRecord(int s, int d, int p,
                   double sleep, int water,
                   String mood, String date) {

        systolic = s;
        diastolic = d;
        pulse = p;
        sleepHours = sleep;
        waterGlasses = water;
        this.mood = mood;
        this.date = date;
    }

    void displayRecord() {
        System.out.println("\nDate: " + date);
        System.out.println("Blood Pressure: "
                           + systolic + "/" + diastolic);
        System.out.println("Pulse Rate: " + pulse + " bpm");
        System.out.println("Sleep: " + sleepHours + " hours");
        System.out.println("Water Intake: "
                           + waterGlasses + " glasses");
        System.out.println("Mood: " + mood);
    }
}

public class BloodPressureWellnessLog {

    static Scanner sc = new Scanner(System.in);

    static WellnessRecord records[] =
            new WellnessRecord[100];

    static int count = 0;

    // Add a new record
    static void addRecord() {

        if (count == records.length) {
            System.out.println("Record storage is full!");
            return;
        }

        System.out.print("Enter date (DD-MM-YYYY): ");
        String date = sc.nextLine();

        System.out.print("Enter systolic reading: ");
        int s = sc.nextInt();

        System.out.print("Enter diastolic reading: ");
        int d = sc.nextInt();

        System.out.print("Enter pulse rate: ");
        int p = sc.nextInt();

        System.out.print("Enter sleep hours: ");
        double sleep = sc.nextDouble();

        System.out.print("Enter water glasses: ");
        int water = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter your mood: ");
        String mood = sc.nextLine();

        records[count] = new WellnessRecord(
                s, d, p, sleep, water, mood, date);

        count++;

        System.out.println("\nRecord added successfully!");
        System.out.println("Remember: This log is for tracking, "
                           + "not medical diagnosis.");
    }

    // Display all records
    static void viewRecords() {

        if (count == 0) {
            System.out.println("No records available!");
            return;
        }

        System.out.println("\n===== WELLNESS HISTORY =====");

        for (int i = 0; i < count; i++) {
            System.out.println("\nRecord " + (i + 1));
            records[i].displayRecord();
        }
    }

    // Calculate average blood pressure
    static void averageBP() {

        if (count == 0) {
            System.out.println("No records available!");
            return;
        }

        int totalSystolic = 0;
        int totalDiastolic = 0;

        for (int i = 0; i < count; i++) {
            totalSystolic += records[i].systolic;
            totalDiastolic += records[i].diastolic;
        }

        double avgS = (double) totalSystolic / count;
        double avgD = (double) totalDiastolic / count;

        System.out.println("\n===== AVERAGE READINGS =====");
        System.out.printf("Average Systolic: %.2f%n", avgS);
        System.out.printf("Average Diastolic: %.2f%n", avgD);

        System.out.println("These averages are for "
                           + "personal tracking only.");
    }

    // Wellness suggestions
    static void wellnessTips() {

        System.out.println("\n===== WELLNESS TIPS =====");
        System.out.println("1. Maintain a regular sleep schedule.");
        System.out.println("2. Stay hydrated throughout the day.");
        System.out.println("3. Include balanced meals in your diet.");
        System.out.println("4. Practice relaxation activities.");
        System.out.println("5. Follow appropriate physical activity.");
        System.out.println("6. Consult a healthcare professional "
                           + "about unusual BP readings.");
    }

    // Main menu
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   BLOOD PRESSURE & WELLNESS LOG");
            System.out.println("================================");
            System.out.println("1. Add New Record");
            System.out.println("2. View All Records");
            System.out.println("3. Calculate Average BP");
            System.out.println("4. Wellness Tips");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addRecord();
                    break;

                case 2:
                    viewRecords();
                    break;

                case 3:
                    averageBP();
                    break;

                case 4:
                    wellnessTips();
                    break;

                case 5:
                    System.out.println(
                        "Thank you for using Wellness Log!");
                    break;

                default:
                    System.out.println(
                        "Invalid choice! Please try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
