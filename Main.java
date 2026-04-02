package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        //Lab 1

        //Q1 take 2 numbers from the user then print the addition,subtract,multiplay,division of them

        System.out.println("Q1 Enter 2 numbers to print the (Addition,Subtract,Multiplay,Divide,Remainder) of them");
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter First Number :");
        int num1 = input.nextInt();
        System.out.println("Please enter Second Number :");
        int num2 = input.nextInt();

        System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
        System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
        System.out.println(num1 + " x " + num2 + " = " + (num1 * num2));
        System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
        System.out.println(num1 + " mod " + num2 + " = " + (num1 % num2));


        //Q2 Take number from the user to print the Multiplay Table
        System.out.println("\nQ2 Enter number to print the Multiplay Table");
        System.out.println("Please enter any Number :");
        int number = input.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + "*" + i + "=" + i * number );
        }

        //Q3 Calculate area and perimeter of a circle
        System.out.println("\nQ3 Calculate area and perimeter of a circle");
        System.out.println("Please enter the Radius :");
        double radius_number = input.nextDouble();
        double perimeter_result = 2 * Math.PI * radius_number;
        double area_result = Math.PI * Math.pow(radius_number, 2);
        System.out.println("perimeter is = " + perimeter_result);
        System.out.println("Area is = " + area_result);

        //Q4 calculate the Average of the numbers
        System.out.println("\nQ4 Calculate the Average of the numbers");
        System.out.println("Enter The count of Number :");
        int count_numbers = input.nextInt();
        int numbers;
        double sum = 0;
        for (int i = 1; i <= count_numbers; i++) {
            System.out.println("Enter an Integer");
            numbers = input.nextInt();
            sum = sum + numbers;
        }
        double average = sum / count_numbers;
        System.out.println("The average is = " + average);


        //Q5 Check what the 3 numbers is equals or not
        System.out.println("\nQ5 Check what the 3 numbers is equals or not ");
        System.out.println("Enter The first Number :");
        int number1 = input.nextInt();
        System.out.println("Enter The second Number :");
        int number2 = input.nextInt();
        System.out.println("Enter The third Number :");
        int number3 = input.nextInt();


        int sum_2 = number1 + number2;
        boolean is_equal;

        if (sum_2 == number3) {
            is_equal = true;
        } else
            is_equal = false;

        System.out.println("The result is : " + is_equal);


        //Q6 Revers any word user input
        System.out.println("\nQ2 Print Revers of The word");
        Scanner revers_word = new Scanner(System.in);
        System.out.println("Enter your words ");
        String word = revers_word.nextLine();
        String reversed = " ";

        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }
        System.out.println("The words after reversed : " + reversed);
        //Q7 Check what the number is odd or even
        System.out.println("\nQ7 Check what the number is odd or even ");
        System.out.println("Enter The Number :");
        int number_checked = input.nextInt();

        if (number_checked % 2 == 0)
            System.out.println("The number is Even");
        else
            System.out.println("The number is Odd");

        //Q8 Convert the temperature in  Centigrade to Fahrenheit
        System.out.println("\nQ8 Convert the temperature in  Centigrade to Fahrenheit");
        System.out.println("Enter The Temperature in Centigrade :");
        double temp_number = input.nextDouble();
        double convert_temp = (temp_number * 1.80) + 32;

        System.out.println("Temperature in Fahrenheit is: " + convert_temp);

        //Q9 Print the char from the index entered
        Scanner index_char =new Scanner(System.in);
        System.out.println("\nQ9 Print character in the given index.");
        System.out.println("Enter your word : ");
        String word_index = index_char.nextLine();
        System.out.println("Enter your index number : ");
        int number_index = index_char.nextInt();

        System.out.println("The char of index is :" + word_index.charAt(number_index));


        //Q10 Calculate Area and Perimeter of a rectangle.
        System.out.println("\nQ10 Calculate Area and Perimeter of a rectangle.");
        System.out.println("please enter the Width of rectangle: ");
        double width_number = input.nextDouble();
        System.out.println("please enter the Height of rectangle: ");
        double height_number = input.nextDouble();
        double area_rectangle = width_number * height_number;
        double perimeter_rectangle = 2 * (height_number + width_number);

        System.out.printf("Area is %.2f * %.2f = %.2f%n", width_number, height_number, area_rectangle);
        System.out.printf("perimeter is 2 * (%.2f + %.2f) = %.2f%n", width_number, height_number, perimeter_rectangle);


        //Q11 Print all Probabilities of 2 numbers
        System.out.println("\nQ11 Print all Probabilities of 2 numbers");
        System.out.println("Enter The first Number :");
        int first_integer = input.nextInt();
        System.out.println("Enter The second Number :");
        int second_integer = input.nextInt();

        if (first_integer == second_integer)
            System.out.println(first_integer + " = " + second_integer);
        if (first_integer != second_integer)
            System.out.println(first_integer + " != " + second_integer);
        if (first_integer > second_integer)
            System.out.println(first_integer + " > " + second_integer);
        if (first_integer < second_integer)
            System.out.println(first_integer + " < " + second_integer);
        if (first_integer >= second_integer)
            System.out.println(first_integer + " >= " + second_integer);
        if (first_integer <= second_integer)
            System.out.println(first_integer + " <= " + second_integer);


        //Q12 Extract the hours and minutes and seconds from second given
        System.out.println("\nQ12 Extract the hours and minutes and seconds from second given");
        System.out.println("Enter The seconds");
        int seconds = input.nextInt();
        int hours_number = seconds / 3600;
        int minutes_number = (seconds % 3600) / 60;
        int second_number = seconds % 60;

        System.out.printf("%02d:%02d:%02d%n ", hours_number, minutes_number, second_number);


        //Q13 Check what if the 4 numbers are equals or not
        System.out.println("\nQ13 Check what if the 4 numbers are equals or not");
        System.out.println("Enter The first Number :");
        int integer1 = input.nextInt();
        System.out.println("Enter The second Number :");
        int integer2 = input.nextInt();
        System.out.println("Enter The three Number :");
        int integer3 = input.nextInt();
        System.out.println("Enter The four Number :");
        int integer4 = input.nextInt();

        if (integer1 == integer2 && integer2 == integer3 && integer3 == integer4)
            System.out.println("Numbers are equal");
        else
            System.out.println("Numbers are not equal!");


        //Q14 Check then print what the number from the user entered (positive,negative,zero)
        System.out.println("\nQ14 Check what the number given is positive,negative,zero");
        System.out.println("Enter any integer:");
        int int_check = input.nextInt();

        if (int_check < 0)
            System.out.println("Number is negative");
        else if (int_check > 0)
            System.out.println("Number is Positive");
        else
            System.out.println("Number is zero");


        //Q15 Count Positive numbers and Negative numbers and Zero numbers
        System.out.println("\nQ15 Count Positive numbers and Negative numbers and Zero numbers");
        System.out.println("Enter numbers (enter -1 to stop):");
        int numbers_ = input.nextInt();
        int count_positive = 0;
        int count_negative = 0;
        int count_zero = 0;

        while (numbers_ != -1) {

            if (numbers_ < 0) {
                count_negative++;
            } else if (numbers_ > 0) {
                count_positive++;
            } else
                count_zero++;

            numbers_ = input.nextInt();

        }
        System.out.println("The count of positive number is " + count_positive);
        System.out.println("The count of negative number is " + count_negative);
        System.out.println("The count of zero number is " + count_zero);


        //Q16 revers the integer from user input
        System.out.println("\nQ16 Revers The Numbers");
        System.out.println("Enter the numbers");
        int orginal_int = input.nextInt();
        int revers_int = 0;

        while (orginal_int != 0) {
            int last_int = orginal_int % 10;
            revers_int = revers_int * 10 + last_int;
            orginal_int = orginal_int / 10;
        }
        System.out.println("Reversed number: " + revers_int);


        //Q17 Select what largest and smallest numbers entered.
        System.out.println("\nQ17 Select what the largest and smallest numbers entered.");
        System.out.println("Enter count of number :");
        int c_number = input.nextInt();
        System.out.println("Enter number: ");
        int first_num = input.nextInt();
        int max_num = first_num;
        int min_num = first_num;

        int i = 1;
        while (i < c_number) {
            System.out.println("Enter number: ");
            first_num = input.nextInt();
            if (first_num > max_num)
                max_num = first_num;
            if (first_num < min_num)
                min_num = first_num;

            i++;
        }
        System.out.println("The large number: " + max_num);
        System.out.println("The small number: " + min_num);


        //Q18 Count The char 'a' from the user word
        Scanner char_a =new Scanner(System.in);
        System.out.println("\nQ8 Count The character ‘a’ ");
        System.out.println("Enter your word");
        String word_enter = char_a.nextLine();
        int count_a = 0;

        for (int n = 0; n < word_enter.length() ; n++) {
            if (word_enter.charAt(n) == 'a')
                count_a++;
        }
        System.out.println("Numbers of a : " + count_a);

    }}