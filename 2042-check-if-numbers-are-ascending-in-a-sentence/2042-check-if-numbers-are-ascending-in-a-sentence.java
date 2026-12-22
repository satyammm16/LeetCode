class Solution {
    public boolean areNumbersAscending(String s) {
        String[] arr=s.split("\\D+");
        int prev=0;
        for(String x:arr){
            if(!x.isEmpty()){
                int a=Integer.parseInt(x);
                if(a<=prev){
                    return false;
                }
                prev=a;
            }
        }
        return true;
    }
}