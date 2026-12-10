class OrderedStream {
    int n;
    String a[];
    int i;
    public OrderedStream(int n) {
        a =new String[n];
        this.n=n;
        i=0;
    }
    
    public List<String> insert(int idKey, String value) {
        --idKey;
        if(idKey>n) return null;
        a[idKey]=value;
        List<String> l = new ArrayList<>();
        while(i<n && a[i]!=null){
            l.add(a[i]);
            i++;
        }
        return l;
    }
}

/**
 * Your OrderedStream object will be instantiated and called as such:
 * OrderedStream obj = new OrderedStream(n);
 * List<String> param_1 = obj.insert(idKey,value);
 */