class Solution {
    public int countNumbersWithUniqueDigits(int n) {
     int ans=0;   
        int [] dp= new int[n+1];
        if(n==0){
            return 1;
        }
        dp[1]=10;
       if (n >= 2) {
            dp[2] = 81;
        }

        for(int i=3;i<=n;i++){
            dp[i]=dp[i-1]*(11-i);
        }
        
        for(int i=1;i<=n;i++){
            ans+=dp[i];
        }
return ans;
    }
}
/**

counthe digits 
if 10 
2 digits and answer is 1
is 100 
9 plus 1
if 1000
only 9

for 1000 
we want 0 
1 
2
3
4


 */