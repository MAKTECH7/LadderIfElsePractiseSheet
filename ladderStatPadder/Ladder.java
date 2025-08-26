public class Ladder {
    public static void main(String[] args) {
        System.out.println("WE ARE DISCUSSING ABOUT LADDER IF ELSE LOOP");

        System.out.println("We are programmed LIFT by using ladderLoop");
        String s = "G";

        String a = "1,2,3,4,5";

        String b = "6,7,8,9,10";
        if (s != "G") {
            System.out.println("we are going to ground");
        } else if (a == "1,2,3,4,5") {
            System.out.println("we are on different floor now you have to change another lift for 6th to 10th floor");
        } else {
            System.out.println("try stairs instead of lift you do not have any knowledge of lift ");
        }

        // now program 2 and different example

        String a1 = "Snake";
        String A = "Gun";
        String b1 = "water";
        String B = "Snake";
        String c = "Gun";
        String C = "Water";

        if (A != a1) {
            System.out.println("Snake will shoot by  gun");
        }
        if (B != b1) {
            System.out.println("Snake will drink water");
        }
        if (C != c) {
            System.out.println("Gun will not work in water");

        }

        // GREETING PROGRAM 3

        int hour = 15; // Assume an hour value (24-hour format)

        if (hour < 12) {
            System.out.println("Good morning! TIME FOR TEA");
        } else if (hour < 18) {
            System.out.println("Good afternoon! ");
        } else {
            System.out.println("Good evening! uncle!");
        }

        // program 4 number checking

        double value = 8.5;

        if (value > 0) {
            System.out.println(value + " is positive.");
        } else if (value < 0) {
            System.out.println(value + " is negative.");
        } else {
            System.out.println(value + " is zero.");
        }

        // season checking program 5

        int month = 9;
        if (month >= 1 && month <= 3) {
            System.out.println("Spring");
        } else if (month >= 4 && month <= 6) {
            System.out.println("Summer");
        } else if (month >= 7 && month <= 9) {
            System.out.println("Autumn");
        } else if (month >= 10 && month <= 12) {
            System.out.println("Winter");
        } else {
            System.out.println("Invalid month");
        }

        // marks calculator program 6

        int marks = 75;

        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 80) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: C");
        }
        // TrafficLights program 7

        String trafficLightColor = "Red";
        if (trafficLightColor == "Red") {
            System.out.println("Stop");
        } else if (trafficLightColor == "Yellow") {
            System.out.println("Prepare to stop");
        } else {
            System.out.println("Go");
        }

        // AgeCategory program 8

        int personAge = 35;
        if (personAge < 18) {
            System.out.println("Child");
        } else if (personAge < 60) {
            System.out.println("Adult");
        } else {
            System.out.println("Senior Citizen");
        }

        // WeekendOrNot program 9

        String day = " Saturday";

        if ((day == "Saturday") || (day == "Sunday")) {
            System.out.println("Weekend hai bhai");
        } else if (day == "Friday") {
            System.out.println("Jumme ka din");
        } else {
            System.out.println("no weekend");
        }

        // BatteryPercentage program 10

        int batteryLevel = 20;
        int BatteryHealth = 98;
        if (batteryLevel >= 20 && BatteryHealth < 50) {
            System.out.println("Low Battery. Please charge your phone.");
        } else if (batteryLevel < 20) {
            System.out.println("Critical Battery. Charge your phone immediately.");
        } else {
            System.out.println("Battery level and battery health is good.");
        }

        // weather checker program 11

        int temperature = 28;
        if (temperature > 30) {
            System.out.println("It's a hot day. Stay hydrated!");
        } else if (temperature < 24) {
            System.out.println("It's a cold day. Dress warmly.");
        } else {
            System.out.println("The weather is moderate. Enjoy your day!");
        }

        // CreditCardReminder program 12

        double creditCardBalance = 500.0;
        if (creditCardBalance < 400) {
            System.out.println("Please make a payment to avoid late fees.");
        } else if (creditCardBalance > 300) {
            System.out.println("You will be get penalty soon ");
        }

        else {
            System.out.println("No outstanding balance. Thank you for your prompt payment.");
        }

        // FitnesSbyAyan program 13

        int dailySteps = 8000;
        int goalSteps = 10000;
        if (dailySteps >= goalSteps) {
            System.out.println("Congratulations! You've reached your daily step goal.");
        } else if (dailySteps == 9000) {

            System.out.println("Still you have to try to walk more ");
        } else {
            System.out.println("Keep moving towards your daily step goal.");
        }

        // program 14

        String menuOption = "Salad";
        if (menuOption == "Burger") {
            System.out.println("Enjoy your burger!");
        } else if (menuOption == "Pizza") {
            System.out.println("A tasty choice! Enjoy your pizza.");
        } else {
            System.out.println("Healthy choice! Enjoy your salad.");
        }

        // program 15 week day

        int day = 5;

        if (day == 1) {
            System.out.println("Sunday");
        } else if (day == 2) {
            System.out.println("Monday");
        } else if (day == 3) {
            System.out.println("Tuesday");
        } else if (day == 4) {
            System.out.println("Wednesday");
        } else if (day == 5) {
            System.out.println("Thursday");
        } else if (day == 6) {
            System.out.println("Friday");
        } else {
            System.out.println("Saturday");
        }

        // Program 16 LargestNumber

        int num1 = 25, num2 = 18, num3 = 30;

        if (num1 >= num2 && num1 >= num3) {
            System.out.println(num1 + " is the largest.");
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println(num2 + " is the largest.");
        } else {
            System.out.println(num3 + " is the largest.");
        }

        // MealTime 17

        int hour = 13;

        if (hour >= 6 && hour < 12) {
            System.out.println("It's breakfast time");
        } else if (hour >= 12 && hour < 18) {
            System.out.println("It's lunch time");
        } else if (hour >= 18 && hour < 21) {
            System.out.println("It's dinner time");
        } else {
            System.out.println("It's Panipuri time");
        }
        // program 18 Book store
        String genre = "Mystery";

        if (genre == "Fiction") {
            System.out.println("It's a fiction book.");
        } else if (genre == "Mystery") {
            System.out.println("It's a mystery book.");
        } else if (genre == "Science Fiction") {
            System.out.println("It's a science fiction book.");
        } else {
            System.out.println("It's a non-fiction book.");
        }
        // traffic rules program 19
        int speed = 75;

        if (speed <= 50) {
            System.out.println("No violation");
        } else if (speed <= 65) {
            System.out.println("Fine: $50");
        } else if (speed <= 80) {
            System.out.println("Fine: $100");
        } else {
            System.out.println("Fine: $200");
        }

        // program 20 movie ticket

        int age = 22;

        if (age < 5 || age >= 60) {
            System.out.println("Free ticket");
        } else if (age < 12) {
            System.out.println("Child ticket: 80rs");
        } else {
            System.out.println("Adult ticket: 120 rs");
        }
    }
}
