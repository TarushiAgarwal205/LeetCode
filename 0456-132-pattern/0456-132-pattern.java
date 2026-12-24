// class Solution {
//     public boolean find132pattern(int[] nums) {
//         int n=nums.length;
//         int num_i=nums[0];
//         for(int j=1;j<n-1;j++){
//             num_i=Math.min(num_i,nums[j-1]);
// for(int k=j+1;k<n;k++){
//     if(num_i<nums[k]&&nums[k]<nums[j]){
//         return true;
//     }
// }
//         }
//         return false;
//     }
// }


class Solution {
    public boolean find132pattern(int[] nums) {
 
 int n=nums.length;
 int num3=Integer.MIN_VALUE;

 Stack<Integer> st=new Stack<>();
 for(int i=n-1;i>=0;i--){
    if(nums[i]<num3){
        return true;
    }
    while(!st.isEmpty()&&st.peek()<nums[i]){
 num3=st.peek();
st.pop();
    }
    st.push(nums[i]);
    }   return false;
 
    }
}