class Solution {
    public boolean checkPerfectNumber(int num) {
        if(num <2) return false;
        int match = num;
        int sum =1;

        for(int i=2 ; i<=num/i; i++){
            if(num % i ==0 ){
                sum = sum + i;
            
                if(i != num /i){
                    sum +=num /i;
                }
            }
        }
        return sum == match;
    }
}