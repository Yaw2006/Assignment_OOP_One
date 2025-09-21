import java.util.Scanner;
public class FootballPlayer {
    public static void main(String[] args) {
        //TASK ONE
        String name;
        int age;
        double height; // changed to double so it can hold decimal height
        int weight;
        int jersey_number;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        name = input.nextLine();
        System.out.print("Enter your age: ");
        age = input.nextInt();
        System.out.print("Enter your height in meters:  ");
        height = input.nextDouble(); // changed to double input for meters
        System.out.print("Enter your weight in pounds: ");
        weight = input.nextInt();
        System.out.print("Enter your jersey number: ");
        jersey_number = input.nextInt();

        System.out.println("Player Name- " + name);
        System.out.println("Age- " + age);
        System.out.println("Height- " + height + "m");
        System.out.println("Weight- " + weight + "lbs");
        System.out.println("Jersey Number- " + jersey_number);

        //TASK TWO
        double pound = 0.45359237;
        int meter = 100;
        double Weight_in_Kilograms = weight * pound;
        int Height_in_centimeters = (int)(height * meter);

        System.out.println("Player Name- " + name);
        System.out.println("Age- " + age);
        System.out.println("Height- " + Height_in_centimeters + "cm");
        System.out.println("Weight- " + (int) Weight_in_Kilograms + "kg");
        System.out.println("Jersey Number- " + jersey_number);

        //TASK THREE
        System.out.println("Player age- " + age);
        age++;
        jersey_number--;
        System.out.println("New age- " + age);
        System.out.println("New jersey Number- " + jersey_number);

        //TASK FOUR
        //Experiment One
        if (age >= 18 && age <= 35 && Weight_in_Kilograms < 90) {
            System.out.println("Eligible");
        } else {
            System.out.println("Not Eligible");
        }

        //Experiment Two
        if (age < 18 || Weight_in_Kilograms >= 90) {
            System.out.println("Player has a problem (either too young or too heavy)");
        }

        //Experiment Three
        int test_age = 25;
        int test_weight = 75;
        if (!(test_age >= 18 && test_age <= 35 && test_weight < 90)) {
            System.out.println("Not Eligible");
        } else {
            System.out.println("Eligible");
        }

        //TASK FIVE
        if (age < 20) {
            System.out.println("Rising Star");
        } else if (age >= 20 && age <= 30) {
            System.out.println("Prime Player");
        } else {
            System.out.println("Veteran");
        }

        //TASK SIX
        System.out.print("Enter your jersey number: ");
        jersey_number = input.nextInt();
        switch (jersey_number) {
            case 1:
                System.out.println("Goalkeeper");
                break;
            case 2:
                System.out.println("defender");
                break;
            case 6:
                System.out.println("midfielder");
                break;
            case 7:
                System.out.println("Winger");
                break;
            case 9:
                System.out.println("Striker");
                break;
            case 10:
                System.out.println("Playmaker");
                break;
            case 11:
                System.out.println("Winger");
                break;
            case 5:
                System.out.println("defender");
                break;
            case 8:
                System.out.println("midfielder");
                break;
            default:
                System.out.println("Player position not known");
        }

        //TASK 7
        //Part A
        System.out.print("Enter your jersey number: ");
        jersey_number = input.nextInt();
        switch (jersey_number) {
            case 1:
                System.out.println("Goalkeeper");
                break;
            case 2:
                System.out.println("defender");
            case 6:
                System.out.println("midfielder");
            case 7:
                System.out.println("Winger");
            case 9:
                System.out.println("Striker");
                break;
            case 10:
                System.out.println("Playmaker");
                break;
            case 11:
                System.out.println("Winger");
                break;
            case 5:
                System.out.println("defender");
                break;
            case 8:
                System.out.println("midfielder");
                break;
            default:
                System.out.println("Player position not known");
        }

        //Part B
        System.out.print("Enter your jersey number: ");
        jersey_number = input.nextInt();
        switch (jersey_number) {
            case 1:
                System.out.println("Goalkeeper");
                break;
            case 2:
            case 5:
                System.out.println("defender");
                break;
            case 6:
            case 8:
                System.out.println("midfielder");
                break;
            case 7:
            case 11:
                System.out.println("Winger");
                break;
            case 9:
                System.out.println("Striker");
                break;
            case 10:
                System.out.println("Playmaker");
                break;
            default:
                System.out.println("Player position not known");
        }

        //TASK 8
        if (age >= 20 && age <= 30) {
            if (Weight_in_Kilograms < 80) {
                System.out.println("Starting Lineup");
            } else {
                System.out.println("Bench");
            }
        } else {
            System.out.println("Bench");
        }

        //TASK 9
        String finalDecision = (age >= 18 && age <= 35 && Weight_in_Kilograms < 90) ? "Play" : "Rest";
        System.out.println("Final Decision: " + finalDecision);

    }
}


