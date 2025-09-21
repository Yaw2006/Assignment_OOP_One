import java.util.Scanner;
public class PlayerSelection {
    public static void main(String[] args) {
        //TASK TEN

        String name;
        int age;
        double height;
        int weight;
        int jersey_number;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        name = input.nextLine();
        System.out.print("Enter your age: ");
        age = input.nextInt();
        System.out.print("Enter your height in meters: ");
        height = input.nextDouble();
        System.out.print("Enter your weight in pounds: ");
        weight = input.nextInt();
        System.out.print("Enter your jersey number: ");
        jersey_number = input.nextInt();


        double pound = 0.45359237;
        int meter = 100;
        double weightKg = weight * pound;
        int heightCm = (int)(height * meter);


        String category;
        if (age < 20) {
            category = "Rising Star";
        } else if (age >= 20 && age <= 30) {
            category = "Prime Player";
        } else {
            category = "Veteran";
        }


        String position;
        switch (jersey_number) {
            case 1:
                position = "Goalkeeper";
                break;
            case 2:
            case 5:
                position = "defender";
                break;
            case 6:
            case 8:
                position = "midfielder";
                break;
            case 7:
            case 11:
                position = "Winger";
                break;
            case 9:
                position = "Striker";
                break;
            case 10:
                position = "Playmaker";
                break;
            default:
                position = "Player position not known";
        }


        String attacker;
        if (jersey_number == 7 || jersey_number == 9 || jersey_number == 10 || jersey_number == 11) {
            attacker = "Yes";
        } else {
            attacker = "No";
        }


        String eligibility;
        if (age >= 18 && age <= 35 && weightKg < 90) {
            eligibility = "Eligible";
        } else {
            eligibility = "Not Eligible";
        }


        String lineup;
        if (category.equals("Prime Player")) {
            if (weightKg < 80) {
                lineup = "Starting Lineup";
            } else {
                lineup = "Bench";
            }
        } else {
            lineup = "Bench";
        }


        String finalDecision = (eligibility.equals("Eligible")) ? "Play" : "Rest";


        System.out.println("----- PLAYER REPORT -----");
        System.out.println("Player: " + name);
        System.out.println("Age: " + age + " (" + category + ")");
        System.out.println("Height: " + heightCm + "cm");
        System.out.println("Weight: " + (int) weightKg + "kg");
        System.out.println("Jersey: " + jersey_number);
        System.out.println("Position: " + position);
        System.out.println("Attacker jersey: " + attacker);
        System.out.println("Eligibility: " + eligibility);
        System.out.println("Lineup Decision: " + lineup);
        System.out.println("Final Decision: " + finalDecision);
        System.out.println("-------------------------");
    }
}



