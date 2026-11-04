package week02exercises;

// Week 2 lab. Fill in the body of each method until all tests are green.
//
// You will see the words "public class" and "public static" here.
// Ignore them until next week. The bodies are written exactly as in the lecture.
//
// Run the tests: right click ExercisesTest, then Run.
public class Exercises
{
    // Task 1 (warm up). true when n is even.
    public static boolean isEven(int n)
    {
        return n % 2 == 0;
    }

    // Task 2. The largest of three numbers.
    public static int max3(int a, int b, int c)
    {
        if (a >= b && a >= c)
        {
            return a;
        }
        else if (b >= a && b >= c)
        {
            return b;
        }
        else
        {
            return c;
        }

    }

    // Task 3. 1 to 5 gives "working day", 6 and 7 give "weekend",
    // everything else gives "invalid". Use a switch expression.
    public static String dayType(int day)
    {
        return switch (day) {
            case 1 ,2 ,3, 4, 5 -> "working day";
            case 6, 7 -> "weekend";
            default -> "invalid";
        };
    }

    // Task 4. The sum 1 + 2 + ... + n. For n smaller than 1 the result is 0.
    public static int sumTo(int n)
    {
        int sum = 0;
        if (n < 1)
            return 0;

        for (int i = 1; i <= n; i++)
            sum += i;

        return sum;
    }

    // Task 5. How many digits the number has. n is never negative. countDigits(0) is 1.
    public static int countDigits(int n) {
        if (n == 0)
            return 1;

        int count = 0;
        while (n > 0)
        {
            count++;
            n /= 10;
        }
        return count;
    }

    // Task 6. The sum of all elements. An empty array gives 0.
    public static int sum(int[] values) {
        if (values == null || values.length == 0)
        {
           return 0;
        }
        int sum = 0;
        for (int value : values)
        {
            sum += value;
        }
        return sum;
    }

    // Task 7. The largest element. The array has at least one element.
    public static int max(int[] values)
    {
        int max = values[0];
        for (int value : values)
        {
            if (value > max)
                max = value;
        }
        return max;
    }

    // Task 8. How many elements are even.
    public static int countEvens(int[] values) {
        int count = 0;
        for (int value : values)
        {
            if (value % 2 == 0)
            {
                count++;
            }
        }
        return count;
    }

    // Task 9. A NEW array with the same elements in reverse order.
    // The array that was passed in must stay unchanged.
    public static int[] reverse(int[] values) {
        int[] newValues = new int[values.length];
        for (int i = 0; i < values.length; i++)
        {
            newValues[i] = values[values.length - i - 1];
        }
        return newValues;
    }

    // Task 10. true when the text reads the same from both ends, like "level".
    // Use text.length() and text.charAt(index).
    public static boolean isPalindrome(String text) {
        for (int i = 0; i < text.length() / 2; i++)
        {
            if (text.charAt(i) != text.charAt(text.length() - i - 1))
            {
                return false;
            }
        }
        return true;
    }

    // Stretch A. The second-largest value. The array holds at least two different values.
    // Example: {4, 9, 9, 7} gives 7.
    public static int secondLargest(int[] values) {
        int largest    = values[0];
        int secLargest = values[0];

        for (int val : values)
        {
            if (val >= largest)
            {
                largest = val;
            }
        }
        for (int val : values)
        {
            if (val > secLargest && val != largest)
            {
                secLargest = val;
            }
        }
        return secLargest;
    }

    // Stretch B. The first n rows of Pascal's triangle as a jagged array.
    // Row 0 is {1}, row 1 is {1, 1}, row 2 is {1, 2, 1}, row 3 is {1, 3, 3, 1}.
    // Each inner number is the sum of the two numbers above it.
    public static int[][] pascal(int n) {
       int[][] pascalArr = new int[n][];
       for (int i = 0; i < n; i++)                  //initializes pascal's triangle. Sets first and-
       {                                            //last element to 1
           pascalArr[i] = new int[i + 1];
           pascalArr[i][0] = 1;
           pascalArr[i][pascalArr[i].length - 1] = 1;
       }

       for (int i = 2; i < pascalArr.length; i++)           //start from index 2 since row 1 and 2 are only 1s
       {
           for (int j = 0; j < pascalArr[i].length; j++)    //inner loop to go through each element of inner-
           {                                                //array
               if (pascalArr[i][j] == 1)                    //skips first and last element
               {
                   continue;
               }
               pascalArr[i][j] = pascalArr[i - 1][j - 1] + pascalArr[i - 1][j]; //assigns the sum from the previous array's
           }                                                                    //adjacent elements to the j index
       }
       return pascalArr;
    }
}