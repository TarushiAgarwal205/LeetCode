// class Solution {
//     public int lastStoneWeightII(int[] stones) {
//         int sum=0;
//         for(int i=0;i<stones.length;i++){
//             sum+=stones[i];
//         }
//         int target=sum/2;
//         int ans=0;
//         ans=sum-2*(solve(stones,0,target));
//     return ans;
//     }
//     public static int solve(int[]stones,int i,int target){
//         if(i==stones.length){
//             return 0;
//         }
//     int include=0;
//     if(stones[i]<=target){
// include=solve(stones,i+1,target-stones[i])+stones[i];
//     }
//     int exclude=solve(stones,i+1,target);
//     return Math.max(include,exclude);
//     }
// }


//memoization

class Solution {
    public int lastStoneWeightII(int[] stones) {
        int sum=0;
        for(int i=0;i<stones.length;i++){
            sum+=stones[i];
        }
        int target=sum/2;
        
        int[][]dp=new int[stones.length][target+1];
        for(int i=0;i<stones.length;i++){
            for(int j=0;j<=target;j++){
                dp[i][j]=-1;
            }
        }
        int ans=0;
        ans=sum-2*(solve(stones,0,target,dp));
    return ans;
    }
    public static int solve(int[]stones,int i,int target,int[][]dp){
        if(i==stones.length){
            return 0;
        }
        if(dp[i][target]!=-1){
            return dp[i][target];
        }
    int include=0;
    if(stones[i]<=target){
include=solve(stones,i+1,target-stones[i],dp)+stones[i];
    }
    int exclude=solve(stones,i+1,target,dp);
    dp[i][target]= Math.max(include,exclude);
    return dp[i][target];
    }
}



