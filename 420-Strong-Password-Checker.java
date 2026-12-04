class Solution {
    public int strongPasswordChecker(String p){
        int n=p.length(),miss=3;
        if(p.chars().anyMatch(Character::isLowerCase)) miss--;
        if(p.chars().anyMatch(Character::isUpperCase)) miss--;
        if(p.chars().anyMatch(Character::isDigit)) miss--;
        int rep=0,one=0,two=0;
        for(int i=0;i<n;){
            int j=i;while(j<n&&p.charAt(j)==p.charAt(i))j++;
            int len=j-i;
            if(len>=3){rep+=len/3;if(len%3==0)one++;else if(len%3==1)two++;}
            i=j;
        }
        if(n<6) return Math.max(miss,6-n);
        if(n<=20) return Math.max(miss,rep);
        int del=n-20;
        rep-=Math.min(del,one);
        rep-=Math.min(Math.max(del-one,0)/2,two);
        rep-=Math.max(del-one-2*two,0)/3;
        return del+Math.max(miss,rep);
    }
}