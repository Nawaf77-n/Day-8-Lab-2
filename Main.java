import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);
        /*
        1. Write a program to find all of the longest word in a given dictionary.
Example:
{"cat", "dog", "red", "is", "am" } Expected Output:
"cat", "dog", "red"
         */

        String[] dictionary = {"cat","dog", "red", "is", "am"};

        int longest = 0;

        for (int i = 0; i <= dictionary.length -1; i++) {
            if (dictionary[i].length() > longest) {
                longest = dictionary[i].length();
            }
        }

        System.out.println("Longest words:");

        for (String word : dictionary) {
            if (word.length() == longest) {
                System.out.print("\"" + word + "\", ");
            }
        }


        /*
        2. Write a program that displays the number of occurrences of an element in the array.
Original Array:
[1,1,1,3,3,5]
Sample Output:
3 occurs 2 times
1 occurs 3 times
9 occurs 0 time
         */

        int[] nums = {1, 1, 1, 3, 3, 5};

        int occ_1 = 0;
        int occ_3 = 0;
        int occ_5 = 0;

        for (int i = 0; i <= nums.length - 1; i++) {

            if (nums[i] == 1) {
                occ_1++;
            }
            if (nums[i] == 3) {
                occ_3++;
            }
            if (nums[i] == 5) {
                occ_5++;
            }
        }

        System.out.println("Enter a number to check how many times repeated");
        int num1 = input.nextInt();
        System.out.println("Enter a number to check how many times repeated");
        int num2 = input.nextInt();
        System.out.println("Enter a number to check how many times repeated");
        int num3 = input.nextInt();

        if (num1 == 1) {
            System.out.println(num1 + " occurs " + occ_1 + " times");
        }
        else if (num1 == 3) {
            System.out.println(num1 + " occurs " + occ_3 + " times");
        }
        else if (num1 == 5) {
            System.out.println(num1 + " occurs " + occ_5 + " times");
        }
        else {
            System.out.println(num1 + " occurs 0 times");
        }

        if (num2 == 1) {
            System.out.println(num2 + " occurs " + occ_1 + " times");
        }
        else if (num2 == 3) {
            System.out.println(num2 + " occurs " + occ_3 + " times");
        }
        else if (num2 == 5) {
            System.out.println(num2 + " occurs " + occ_5 + " times");
        }
        else {
            System.out.println(num2 + " occurs 0 times");
        }

        if (num3 == 1) {
            System.out.println(num3 + " occurs " + occ_1 + " times");
        }
        else if (num3 == 3) {
            System.out.println(num3 + " occurs " + occ_3 + " times");
        }
        else if (num3 == 5) {
            System.out.println(num3 + " occurs " + occ_5 + " times");
        }
        else {
            System.out.println(num3 + " occurs 0 times");
        }


        /*
        3.Write a program to find the k largest elements in a given array. Elements in the array can be in any order.
        Original Array:
[1, 4, 17, 7, 25, 3, 100]
Expected Output:
3 largest elements of the said array are:
100 25 17
         */






        /*
        4. Create a method to reverse an array of integers. Implement the method without creating a new array.
Original Array:
[5,4,3,2,1] Expected Output:
Reversed Array:
12345
         */

        ArrayList<Integer> pre_rev = new ArrayList<>();

        pre_rev.add(5);
        pre_rev.add(4);
        pre_rev.add(3);
        pre_rev.add(2);
        pre_rev.add(1);

        System.out.println("Reversed Array: \n" + rev(pre_rev));


        /*
        5. Write a menu driven Java program with following option:
1. Accept elements of an array
2. Display elements of an array
3. Search the element within array
4. Sort the array
5. To Stop the size of the array should be entered by the user.
         */


        ArrayList<Integer> menu_ = new ArrayList<>();
        System.out.println("Enter the size of the array:");
        int max_size = input.nextInt();

        while (true) {

           System.out.println("Enter the number of your request: \n" +
                   "1. Accept elements of an array\n" +
                   "2. Display elements of an array\n" +
                   "3. Search the element within array \n" +
                   "4. Sort the array\n" +
                   "5. To Stop the size of the array should be entered by the user.\n");

           int menu = input.nextInt();
           int num_add;

           switch (menu) {
               case 1:

                   if (menu_.size() == max_size) {
                       System.out.println("The array is already full");
                       break;
                   }

                   do {
                       System.out.println("\nEnter a number to the array \nEnter -1 to stop");
                       num_add = input.nextInt();
                       if (num_add != -1) {
                       menu_.add(num_add);
                       }
                   } while (num_add != -1 && menu_.size() < max_size);
                   break;
               case 2:
                   System.out.println("The elements of the array: " + menu_);
                   break;
               case 3:
                   System.out.println("Enter a number to check if it's in the array or not: ");
                   int check = input.nextInt();

                   boolean found = false;

                   for (int in : menu_) {
                       if (check == in) {
                           found = true;
                           break;
                       }
                   }

                   if (found) {
                       System.out.println(check + " is in the array");
                   } else {
                       System.out.println(check + " is not in the array");
                   }
                   break;
               case 4:
                   for (int n = 0; n < menu_.size(); n++) {
                       for (int o = 0; o < menu_.size() - 1; o++) {
                           if (menu_.get(o) > menu_.get(o + 1)) {
                               int temp_value = menu_.get(o);
                               menu_.set(o, menu_.get(o + 1));
                               menu_.set(o + 1, temp_value);
                           }
                       }
                   }

                   System.out.println("Sorted array: " + menu_);
                   break;
               case 5:
                   System.out.println("Program stopped");
                   return;
               default:
                   System.out.println("Wrong input");
           }
       }


        /*
        6. Create a method that generates a random number within a given range. Allow the user to specify the range and call the method to display random numbers.
Hint: use Random class
Sample Output:
Enter the minimum value of the range: 10
Enter the maximum value of the range: 100
Enter the number of random numbers to generate: 5 Random numbers within the specified range:
71 - 98 - 96 - 71 - 71
         */

        System.out.println("Enter the minimum value of the range: ");
        int min = input.nextInt();
        System.out.println("Enter the maximum value of the range: ");
        int max = input.nextInt();

        System.out.println("Enter the number of random numbers to generate: ");
        int ran_print = input.nextInt();

        if (min > max) {
            System.out.println("Wrong! The minimum can't be greater than maximum");
        } else {
            System.out.print( "Random numbers within the specified range: ");
            for (int i = 0; i <= ran_print; i++) {
                System.out.print( ran(min, max + 1) + " - ");
            }
        }


        /*
        7. Write a program that checks the strength of a password. Create a method that evaluates a password based on criteria like length, inclusion of special characters, and uppercase/lowercase letters.
- We have three methods: checkLength, checkSpecialCharacters, and checkUpperCaseLowerCase, each of which assigns a score based on specific criteria.
- The totalScore is calculated by adding the scores from these methods.
- Classify the password as strong (8 or more), moderately strong (5 or more), or weak based on the totalScore. - The criteria for scoring:
• Length: 0-5 characters (0 points), 6-7 characters (2 points), 8 or more characters (3 points).
• Special characters: Absence (0 points), Presence (2 points).
• Uppercase and lowercase letters: Absence of both (0 points), presence of both (3 points).
Example:
Enter a password: 3456 Expected Output:
Password is weak.
         */





        /*
        8. Create a method that generates the Fibonacci sequence up to a specified number of terms.
Hint: The Fibonacci sequence is a mathematical sequence of numbers that starts with O and 1, and each subsequent number in the sequence is the sum of the two preceding ones.
Example:
Enter the number of Fibonacci terms to generate: 10
Expected Output:
Fibonacci sequence with 10 terms:
0112358 13 2134
         */






    }


/*
-------------------------------------------------------------------------------------------------------------
 */


    /*
    4. Create a method to reverse an array of integers. Implement the method without creating a new array.
Original Array:
[5,4,3,2,1] Expected Output:
Reversed Array:
12345
     */

    public static ArrayList<Integer> rev (ArrayList<Integer> not_rev) {

        ArrayList<Integer> reversed = new ArrayList<>();

        for (int i = not_rev.size() - 1; i >= 0; i--) {
            reversed.add(not_rev.get(i));
        }
        return reversed;
    }


    /*
    6. Create a method that generates a random number within a given range. Allow the user to specify the range and call the method to display random numbers.
Hint: use Random class
Sample Output:
Enter the minimum value of the range: 10
Enter the maximum value of the range: 100
Enter the number of random numbers to generate: 5 Random numbers within the specified range:
71 - 98 - 96 - 71 - 71
     */

    public static int ran(int num1, int num2) {
        Random random = new Random();
        return random.nextInt(num1, num2);
    }




}