class Solution {
    public boolean isPalindrome(String s) {
        StringBuffer r = new StringBuffer();
        int i=s.length()-1;
        if(s.equals(" "))return true;
        while(i>=0){
            
            if(Character.isLetterOrDigit(s.charAt(i))){
                r.append(Character.toLowerCase(s.charAt(i)));
            }
            i--;
        }
        String s2= new String(r);
        String s1= r.reverse().toString();
        if(s1.equals(s2)){
            return true;
        }
        return false;
    }
}