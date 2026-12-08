class Solution {
    public int subtractProductAndSum(int n) {
        int d =0;
        int p=1;
        int s=0;
        while(n!=0){
            d=n%10;
            p=p*d;
            s+=d;
            n=n/10;
        }
        return (p-s);
    }
}