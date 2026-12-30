class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder actuals = new StringBuilder();
        StringBuilder actualt = new StringBuilder();
        int hashcount = 0;
        for(int i = s.length() - 1; i >= 0; i--){
            if(s.charAt(i) == '#'){
                hashcount++;
                continue;
            }
            if(hashcount > 0){
                hashcount--;
            }else{
                actuals.insert(0,s.charAt(i));//0 is for insert at the beginning
            }
        }
        hashcount = 0;
        for(int i = t.length() - 1; i >= 0; i--){
            if(t.charAt(i) == '#'){
                hashcount++;
                continue;
            }
            if(hashcount > 0){
                hashcount--;
            }else{
                actualt.insert(0,t.charAt(i));
            }
        }
        if(actuals.toString().equals(actualt.toString())){
            return true;
        }
        return false;
    }
}