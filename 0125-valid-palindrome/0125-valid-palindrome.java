class Solution {
    public boolean isPalindrome(String s) {
        int i=0;
        int j=s.length()-1;
        s=s.toLowerCase();
        while(i<j)
        {
            while(i<j && !Character.isLetterOrDigit(s.charAt(i)))  //while(s.charAt(i)!=) 
                i++;
            
            while(j>0 && !Character.isLetterOrDigit(s.charAt(j))) //while(s.charAt(j)==' ')
                j--;
            
            if(Character.isLetterOrDigit(s.charAt(i)) && Character.isLetterOrDigit(s.charAt(j)) && s.charAt(i)!=s.charAt(j))
                return false;
            
            i++;
            j--;
        }
        return true;
    }
}