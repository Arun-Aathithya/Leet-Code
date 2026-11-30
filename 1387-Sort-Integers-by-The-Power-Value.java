class Solution {
    public int getKth(int lo, int hi, int k) {
        List<int[]> list = new ArrayList<>();
        for(int i=lo;i<=hi;i++) list.add(new int[]{power(i), i});
        list.sort((a,b)-> a[0]!=b[0] ? a[0]-b[0] : a[1]-b[1]);
        return list.get(k-1)[1];
    }
    private int power(long n){
        int steps=0;
        while(n>1){
            n = n%2==0 ? n/2 : 3*n+1;
            steps++;
        }
        return steps;
    }
}