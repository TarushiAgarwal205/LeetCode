// class Solution {
//     public int change(int amount, int[] coins) {
//         return helper(coins, coins.length - 1, amount);
//     }
//     public static int helper(int[]coins,int i,int amount){
//         if(i<0){
//             return 0;
//         }
//         if(amount==0){
//             return 1;
//         }int take=0;
//     if (coins[i] <= amount) {
//              take= helper(coins, i, amount - coins[i]);
     
//         }
//         int nottake=helper(coins,i-1,amount);
//         return take+nottake;
//     }
// }

//memoization
class Solution {
    public int change(int amount, int[] coins) {
 int n=coins.length-1;

 int[][]dp=new int[n+1][amount+1];
 for(int i=0;i<=n;i++){
    for(int j=0;j<=amount;j++){
        dp[i][j]=-1;
    }
 }
 return helper(coins,n,amount,dp);
 
    }
    public static int helper(int[]coins,int i,int amount,int [][]dp){
        if(i<0){
            return 0;
        }
        if(amount==0){
            return 1;
        }
        if(dp[i][amount]!=-1){
            return dp[i][amount];
        }
int take=0;
if(coins[i]<=amount){
    take=helper(coins,i,amount-coins[i],dp);
}
int nottake=helper(coins,i-1,amount,dp);

 dp[i][amount]=take+nottake;
return dp[i][amount];
    }
}