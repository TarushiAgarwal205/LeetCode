// class Solution {
//     public int coinChange(int[] coins, int amount) {
     
//      int ans=helper(coins,amount,coins.length-1);
//      if(ans==Integer.MAX_VALUE){
//         return -1;
//      }
//      return ans;
//       }
//       public static int helper(int coins[],int amount,int i){
//          if(amount==0){
//             return 0;
//         }
//         if(i<0){
//             return Integer.MAX_VALUE;
//         }
       
//         int take=Integer.MAX_VALUE;
//         if(coins[i]<=amount){
//         int result=helper(coins,amount-coins[i],i);
//          if(result!=Integer.MAX_VALUE){
//             take=1+result;
//          }
//          }

//         int nottake=helper(coins,amount,i-1);
//         return Math.min(take,nottake);
//       }
// }
//memoization
class Solution {
    public int coinChange(int[] coins, int amount) {
int n=coins.length-1;
int [][]dp=new int [n+1][amount+1];

for(int i=0;i<=n;i++){
    for(int j=0;j<=amount;j++){
    dp[i][j]=-1;
}}

int ans=helper(coins,amount,n,dp);
if(ans==Integer.MAX_VALUE){
    return -1;
}

return ans;

    }
    public static int helper(int []coins,int amount,int i,int[][]dp){
        if(amount==0){
            return 0;
        }
        if(i<0){
            return Integer.MAX_VALUE;
        }
        if(dp[i][amount]!=-1){
            return dp[i][amount];
        }
        int take=Integer.MAX_VALUE;
        if(coins[i]<=amount){
            int result=helper(coins,amount-coins[i],i,dp);
        
        if(result!=Integer.MAX_VALUE){
            take=1+result;
        }}
        int nottake=helper(coins,amount,i-1,dp);
dp[i][amount]= Math.min(take,nottake);
return dp[i][amount];
    }

}






















