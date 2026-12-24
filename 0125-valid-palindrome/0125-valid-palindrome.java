class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder str = new StringBuilder();
        s=s.toLowerCase();
        s=s.replaceAll("[^a-z0-9]","");
        for(int i=0,j=s.length()-1; i<s.length()-1 && j>=0;i++,j--){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
        }
        return true;
    }
}