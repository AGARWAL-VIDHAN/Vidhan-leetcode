class Solution {
    public boolean checkZeroOnes(String s) {
        int currzeroes=0,maxzeroes=0;
        int currones=0,maxones=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                currones++;
                currzeroes=0;
                maxones=Math.max(currones,maxones);
            }
            else{
                currzeroes++;
                currones=0;
                maxzeroes=Math.max(currzeroes,maxzeroes);
            }
        }
        if(maxones>maxzeroes){
            return true;
        }
        return false;
    }
}