class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int first = -1; 
        int sec = -1;

        for(char ch: s.toCharArray()) {

            if (Character.isDigit(ch)) {
                
                int num = ch - '0';

                if(num > first) {
                    sec = first;
                    first = num;
                }
                else if(num > sec && num < first) {
                    sec = num;
                }
            }
            
        }

        return sec;
    }
}