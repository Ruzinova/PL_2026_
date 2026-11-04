package week02exercises;

public class Main {
    void main() {
       System.out.println(Exercises.isEven(5));

       System.out.println(Exercises.max3(1,2,3));

       System.out.println(Exercises.dayType(15));

       System.out.println(Exercises.sumTo(5));

       System.out.println(Exercises.countDigits(15));

       int[] arr = {1,2,5,3,4};
       System.out.println(Exercises.sum(arr));
       System.out.println("Max:" + Exercises.max(arr));
       System.out.println(Exercises.countEvens(arr));

       int[] newArr = Exercises.reverse(arr);
       System.out.println(Exercises.isPalindrome("level"));
       System.out.println(Exercises.secondLargest(arr));
    }
}
