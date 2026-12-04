class Solution {
    public String discountPrices(String sentence,int discount){
        String[] words=sentence.split(" ");
        double factor=(100-discount)/100.0;
        for(int i=0;i<words.length;i++){
            if(words[i].length()>1 && words[i].charAt(0)=='$'){
                boolean ok=true;
                for(int j=1;j<words[i].length();j++) if(!Character.isDigit(words[i].charAt(j))) ok=false;
                if(ok){
                    double p=Long.parseLong(words[i].substring(1))*factor;
                    words[i]=String.format("$%.2f",p);
                }
            }
        }
        return String.join(" ",words);
    }
}