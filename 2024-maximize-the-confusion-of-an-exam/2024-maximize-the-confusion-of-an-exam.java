class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int l=0;
        int r=0;
        int maxlen=0;
        int[] arr=new int[2];
        int maxf=0;
        while(r<answerKey.length()){
            if(answerKey.charAt(r)=='T'){
                arr[0]++;
                maxf=Math.max(maxf,arr[0]);
            }
            else{
                arr[1]++;
                maxf=Math.max(maxf,arr[1]);
            }
            if((r-l+1)-maxf>k){
                if(answerKey.charAt(l)=='T'){
                    arr[0]--;
                }
                else{
                    arr[1]--;
                }
                l++;
            }
            maxlen=Math.max(maxlen,r-l+1);
            r++;
        }
        return maxlen;
    }
}