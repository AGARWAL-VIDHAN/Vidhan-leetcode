class Solution {
    public boolean checkOnesSegment(String s) {
        int currones=0;
        int count=0;
        if(s.length()==1 && s.charAt(0)=='1'){
            return true;
        }
        for (int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                currones++;  
            }    
        }
        for(int i=0;i<currones;i++){
            count++;
            if(s.charAt(i)=='0'){
                count--;
                break;
            }
        }
        if(count==currones){
            return true;
        }
        return false;
    }
}