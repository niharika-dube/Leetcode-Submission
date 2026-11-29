class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String>res=new ArrayList<>();
        if(s.length()<4||s.length()>12) return res;
        List<String> parts=new ArrayList<>();
        backtrack(s,0,parts,res);
        return res;
    }

    private void backtrack(String s, int start,List<String>parts,List<String> res){
        if(parts.size()==4){
        if(start ==s.length()){
            res.add(String.join(".",parts));
        }
        return;
    }
     for(int len =1; len <=3 && start+len<=s.length();len++){
        String segment=s.substring(start,start+len);

        if(len > 1 && segment.charAt(0)=='0')break;

        if(Integer.parseInt(segment)<=255){
            parts.add(segment);
            backtrack(s,start+len,parts,res);
            parts.remove(parts.size()-1);
        }
    }
}
}