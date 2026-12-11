class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<List<Integer>> l = new ArrayList<>();
        for(int i =0; i<=rowIndex; i++){
            l.add(new ArrayList<>());
            for(int j=0; j<i+1; j++){
                if(j==0||j==i){
                    l.get(i).add(j,1);
                }
                else{
                    int val = l.get(i-1).get(j-1)+l.get(i-1).get(j);
                    l.get(i).add(j,val);
                }
            }
        }
        return l.get(rowIndex);
    }
}