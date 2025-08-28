//HashMap is used to convert different types of variables
import java.util.HashMap;
//Scanner so you could get user input
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[]args){

        //Say hello:
        System.out.print("Welcome to my calorie counter app, Created by Zaki!\n");

        //Declaring Variables:
        double weight;
        double height;
        int age;
        String gender;
        double calc;
        double BMR;
        double TDEE;
        int level;
        int midValue;
        double activity;
        double calorie;
        String goal;
        String error = "Invalid input, try again";
        //this is so the program repeats its self:
        boolean valid = false;
        String retry;

        //create a new Scanner to get user input:
        Scanner scanner = new Scanner(System.in);

        //HashMap 1: Convert String to Int:
        HashMap<String, Integer> stringToInt /*you can name it anything you want*/ = new HashMap<>();
        stringToInt.put("gain", 200);
        stringToInt.put("lose", -200);
        stringToInt.put("maintain", 0);

        //HashMap 2: Convert Int to Double:
        HashMap<Integer, Double> intToDouble/*Same thing this is just a naming*/ = new HashMap<>();
        intToDouble.put(1, 1.2);
        intToDouble.put(2, 1.375);
        intToDouble.put(3, 1.55);
        intToDouble.put(4, 1.725);
        intToDouble.put(5, 1.9);
        do {
            //get user's weight:
            System.out.print("Please enter your weight in Kgs: ");
            String weightCheck = scanner.nextLine();
            weightCheck = weightCheck.replaceAll("[^\\d.]","").trim();
            if (weightCheck.isEmpty()){
                System.out.println(error);
                continue;
            }
            weight = Double.parseDouble(weightCheck);

            //Make a weight limit:
            if (weight <= 0 || weight >= 500) {
                System.out.println(error);
                continue;
            }

            //get user's height:
            System.out.print("Please enter your height in cm: ");
            String heightCheck = scanner.nextLine();
            heightCheck = heightCheck.replaceAll("[^\\d.]","").trim();
            if (heightCheck.isEmpty()){
                System.out.println(error);
                continue;
            }
            height = Double.parseDouble(heightCheck);

            //Make a height limit:
            if (height <= 10 || height >= 300){
                System.out.println(error);
                continue;
            }

            //get user's age:
            System.out.print("Please enter your age in years: ");
            String ageCheck = scanner.nextLine();
            ageCheck = ageCheck.replaceAll("[^\\d.]","").trim();
            if (ageCheck.isEmpty()){
                System.out.println(error);
                continue;
            }
            age = Integer.parseInt(ageCheck);

            //Make an age limit:
            if (age <= 0 || age >= 150){
                System.out.println(error);
                continue;
            }

            //get user's activity level and then convert it using the last HashMap:
            System.out.print("what's your activity level from a scale of 1-5: ");
            String levelCheck = scanner.nextLine();
            levelCheck = levelCheck.replaceAll("[^\\d.]","").trim();
            if (levelCheck.isEmpty()){
                System.out.println(error);
                continue;
            }
            level = Integer.parseInt(levelCheck);

            //Convert activity using the last HashMap:
            activity = intToDouble.getOrDefault(level, 1.5);

            //get user's  goal and convert it to a value + - 200:
            System.out.print("what's your goal (gain/maintain/lose) weight: ");
            goal = scanner.next().toLowerCase();
            midValue = stringToInt.getOrDefault(goal, 0);

            //get user's gender to count BMR:
            System.out.print("are you Male/female: ");
            gender = scanner.next().trim();
            gender = gender.replaceAll("[^a-zA-Z]", "");

            // var to avoid repetition:
            calc = 10 * weight + 6.25 * height - 5 * age;

            // use if for two possibilities male/female while ignoring case:
            if (gender.equalsIgnoreCase("male")) {

                //Make all the calc's but declaring them outside if statement for cleaner code:
                BMR = calc + 5;
                TDEE = BMR * activity;
                calorie = TDEE + midValue;

                //give the user the result
                System.out.println("you should eat around : " + calorie + " calories so you can " + goal + " weight!");
                System.out.print("Thank you for using zaki's program!\nDo you want to retry y/n: ");
                retry = scanner.next().trim();
                if(retry.equalsIgnoreCase("n")){
                    valid = true;
                }else {
                    scanner.nextLine();;
                }
            } else if (gender.equalsIgnoreCase("female")) {

                BMR = calc - 161;
                TDEE = BMR * activity;
                calorie = TDEE + midValue;

                System.out.println("you should eat around : " + calorie + " calories so you can " + goal + " weight!");
                System.out.print("Thank you for using zaki's program!\nDo you want to retry y/n: ");
                retry = scanner.next().trim();
                if(retry.equalsIgnoreCase("n")){
                    valid = true;
                }else {
                    scanner.nextLine();;
                }
            }
        }
        while (!valid);
        scanner.close();
    }
}