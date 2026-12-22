class Solution {
    public boolean isSubsequence(String s, String t) {
        int l=0;
        if(s.length()==0){
            return true;
        }
        if(t.length()==0){
            return false;
        }
        boolean found=false;
        for(int i=0;i<t.length();i++){
            if(l<s.length()){
            if(s.charAt(l)==t.charAt(i)){
                l++;
                found=true;
            }else{
                found=false;
            }
            }
        }
        if(l!=s.length()){
            return false;
        }
        return found;
    }
}