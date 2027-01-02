class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int secMax = -1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int x = ch - '0';
                if(x > max){
                    secMax = max;
                    max = x;
                }else if(x > secMax && x != max ){
                    secMax = x;
                }
            }
        }
        return secMax;
    }
}