// https://leetcode.com/problems/richest-customer-wealth/description/?envType=problem-list-v2&envId=array
// Q : 1672

public class twodimwealth {
    public static void main(String[] args) {
        int[][] arr = {{2,4,5},{2,1,3},{8,9}};
        System.out.println(maximumWealth(arr));
    }

    static int maximumWealth(int[][] accounts) {
        int ans = 0;
          for(int row = 0;row < accounts.length;row++){
              int sum = 0;
              for(int col = 0;col < accounts[row].length;col++){
                  sum += accounts[row][col];
              }
              if(sum > ans){
                  ans = sum;
              }
          }
          return ans;
    }
}
