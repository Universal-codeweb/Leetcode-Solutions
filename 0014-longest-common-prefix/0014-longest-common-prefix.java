class Solution {
    public String longestCommonPrefix(String[] strs) {
        int l=0;
        for(int i=1; i<strs.length; i++){
            String cp ="";
            if(strs[0].length()>=strs[i].length()){
                l= strs[i].length();
            }
            for(int j=0; j<l; j++){
                if(strs[0].charAt(j)==strs[i].charAt(j))cp+=strs[i].charAt(j);
                else break;
            }
            strs[0]=cp;
        }
        return strs[0];
    }
}