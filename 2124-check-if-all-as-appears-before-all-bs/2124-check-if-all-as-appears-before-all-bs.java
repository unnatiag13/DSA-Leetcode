class Solution {
    public boolean checkString(String s) {
        boolean isA = true;
        for(char c:s.toCharArray()){
            if(c=='b') isA = false; 
            if(!isA && c=='a'){
                return false;
            }
        }
        return true;

    }
}