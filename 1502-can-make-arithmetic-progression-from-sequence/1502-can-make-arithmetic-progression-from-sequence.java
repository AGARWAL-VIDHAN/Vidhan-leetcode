class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        Arrays.sort(arr);
        for(int i=0;i+2<arr.length;i++){
            if(Math.abs(arr[i]-arr[i+1])==Math.abs(arr[i+1]-arr[i+2])){
                continue;
            }
            else{
                return false;
            }
        }
       return true; 
    }
}