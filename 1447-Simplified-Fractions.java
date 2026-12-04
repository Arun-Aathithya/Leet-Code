import java.util.*;
class Solution {
    public List<String> simplifiedFractions(int n){
        List<String> r=new ArrayList<>();
        for(int d=2;d<=n;d++) for(int num=1;num<d;num++) if(gcd(num,d)==1) r.add(num+"/"+d);
        return r;
    }
    private int gcd(int a,int b){return b==0?a:gcd(b,a%b);}
}