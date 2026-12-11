class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int l=0;
        int r=0;
        int maxlen=0;
        int t=0;
        int f=0;
        int maxf=0;
        while(r<answerKey.length()){
            if(answerKey.charAt(r)=='T'){
                t++;
                maxf=Math.max(maxf,t);
            }
            else{
                f++;
                maxf=Math.max(maxf,f);
            }
            if((r-l+1)-maxf>k){
                if(answerKey.charAt(l)=='T'){
                    t--;
                }
                else{
                    f--;
                }
                l++;
            }
            maxlen=Math.max(maxlen,r-l+1);
            r++;
        }
        return maxlen;
    }
}