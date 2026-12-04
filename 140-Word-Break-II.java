import java.util.*;
class Solution {
    public List<String> wordBreak(String s,List<String> wordDict){
        return build(s,0,new HashSet<>(wordDict),new HashMap<>());
    }
    private List<String> build(String s,int st,Set<String> w,Map<Integer,List<String>> m){
        if(m.containsKey(st)) return m.get(st);
        List<String> r=new ArrayList<>();
        if(st==s.length()){r.add("");return r;}
        for(int e=st+1;e<=s.length();e++){
            String word=s.substring(st,e);
            if(w.contains(word)) for(String rest:build(s,e,w,m)) r.add(rest.isEmpty()?word:word+" "+rest);
        }
        m.put(st,r);return r;
    }
}