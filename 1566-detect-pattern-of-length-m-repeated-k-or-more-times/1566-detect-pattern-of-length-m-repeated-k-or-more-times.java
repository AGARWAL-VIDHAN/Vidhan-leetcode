class Solution {
    public boolean containsPattern(int[] arr, int m, int k) {
        int c=0;
        for(int i=0,j=i+m;j<arr.length;i++,j++){
            if(arr[i]!=arr[j]){
                c=0;
            }
            else{
                c++;
                if(c>=(k-1)*m){
                    return true;
                }
            }
        }
        return false;
    }
}