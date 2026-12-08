class Solution {
    public int minimumAverageDifference(int[] nums) {
        // YZ^den aldığım tek tavisye int yerine long dizi açmak, gerisi el emeği göz nuru :)
        int n = nums.length;
        long[] sum = new long[n+1];
        sum[0] = 0;
        for(int i=1 ; i<=n; i++)
            sum[i] += sum[i-1] + nums[i-1];
        int[] mutlakFarklar = new int[n];
        for(int i=1; i<n; i++){
            mutlakFarklar[i-1] = (int)Math.abs((sum[i]/i) - (sum[n] - sum[i])/ (n-i));
        }
        mutlakFarklar[n-1] = (int)Math.abs((sum[n]/n));
        int enKucuk = mutlakFarklar[0];
        int enKucukIndis = 0;
        for(int i=1; i<n; i++){
            if(mutlakFarklar[i] < enKucuk){
                enKucuk = mutlakFarklar[i];
                enKucukIndis = i;
            }
        }
        return enKucukIndis;
    }
}
