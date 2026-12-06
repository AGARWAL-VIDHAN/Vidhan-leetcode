class Solution {
    public int captureForts(int[] forts) {
        int res=0;
        int j=0;
        for(int i=0;i<forts.length;i++){
            if(forts[i]!=0){
                if(forts[i]==-forts[j]){
                    res =Math.max(res,i-j-1);
                }
                j=i;
            }
        }
        return res;
    }
}