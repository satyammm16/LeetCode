class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> a= new ArrayList<>();
        int max=0;
        for(int i=0;i<candies.length;i++){
            if(max<candies[i]){
                max=candies[i];
            }
        }
        for(int j=0;j<candies.length;j++){
            if(max<=candies[j]+extraCandies){
                a.add(true);
            }
            else{
                a.add(false);
            }
        }
    return a;
    }
}