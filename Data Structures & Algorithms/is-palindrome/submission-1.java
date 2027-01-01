class Solution {
    public boolean isPalindrome(String s) {
        String smallcase=s.toLowerCase();
        int n=s.length()-1;
        int i=0;
        while(i<=n){
            if(!Character.isLetterOrDigit(smallcase.charAt(i))){
                i++;
                continue;
            }
            if(!Character.isLetterOrDigit(smallcase.charAt(n))){
                n--;
                continue;
            }
            
            char ch1=smallcase.charAt(i++);
            char ch2=smallcase.charAt(n--);
            if(ch1!=ch2){
                return false;
            }
        }
        return true;
    }
}
