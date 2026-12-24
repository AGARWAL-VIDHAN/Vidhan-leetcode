class Solution {
    public int minLengthAfterRemovals(String s) {
        int count_a=0;
        int count_b=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a'){
                count_a++;
            }
            else{
                count_b++;
            }
        }
        return Math.abs(count_a-count_b);
    }
}