class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        HashMap<Integer,String> mpp=new HashMap<>();
        String[] arr=new String[heights.length];
        for(int i=0;i<heights.length;i++){
            mpp.put(heights[i],names[i]);
        }
        Arrays.sort(heights);
        for(int i=heights.length;i>0;i--){
              arr[heights.length-i]=mpp.get(heights[i-1]);
        }
        return arr;
    }
}