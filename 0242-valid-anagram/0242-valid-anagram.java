class Solution {
    public boolean isAnagram(String s, String t) {
        char f[]=s.toCharArray();
        char l[]=t.toCharArray();
        Arrays.sort(f);
        Arrays.sort(l);
        if(Arrays.equals(f,l)) return true;
        return false;
    }
}