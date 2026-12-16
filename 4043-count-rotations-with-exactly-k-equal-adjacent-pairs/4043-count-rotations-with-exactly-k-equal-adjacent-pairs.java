class Solution {
    public int countRotations(String s, int k) {
        String newS=s+s;
        int count=0;
        for(int i=0;i<s.length();i++){
            int score=0;
            for(int j=i;j+1<i+s.length();j++){
                if(newS.charAt(j)==newS.charAt(j+1)){
                    score++;
                }
            }
            if(score==k){
                count++;
            }
        }
        return count;
    }
}