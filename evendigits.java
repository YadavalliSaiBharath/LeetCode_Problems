// https://leetcode.com/problems/find-numbers-with-even-number-of-digits/?envType=problem-list-v2&envId=array
// Leetcode : Q : 1295
public class evendigits {
    static int findNumbers(int[] nums) {
        int count = 0;
        for(int num : nums){
            if(even(num)){
                count++;
            }
        }
        return count;
    }

    static int digit2(int num){
        int count = 0;

        if (num < 0){
            num = num * -1;
        }
        if(num == 0){
            return 1;
        }
        return (int)(Math.log10(num) +1);
    }

    static int digits(int num){
        int count = 0;

        if (num < 0){
            num = num * -1;
        }
        if(num == 0){
            return 1;
        }
        while(num > 0){
            count++;
            num /= 10;
        }
        return count;
    }

    static boolean even(int num){
        int noofdigits = digit2(num);

        return noofdigits % 2 == 0;
    }

    public static void main(String[] args) {
        int[] numms = {323,43,55,6767,231,2};
        System.out.println(findNumbers(numms));
    }
}

