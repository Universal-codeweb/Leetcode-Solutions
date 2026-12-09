class Solution {
    public boolean isPalindrome(String s) {
        StringBuffer r = new StringBuffer();
        if(s.equals(" ")) return true;
        for(int i=0; i<s.length();i++){
            char ch = Character.toLowerCase(s.charAt(i));
            if(Character.isLetterOrDigit(ch)){
                r.append(ch);
            }
        }
        String s2= new String(r);
        String s1= r.reverse().toString();
        if(s1.equals(s2)){
            return true;
        }
        return false;
    }
}