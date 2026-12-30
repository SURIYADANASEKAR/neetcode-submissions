class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()){
            return false;
        }

        StringBuilder str = new StringBuilder(s);

        //racecar

        for( char c : t.toCharArray()){

            for(int i =0;i<str.length();i++){
                if (c == str.charAt(i)){
                    str.deleteCharAt(i);
                    break;
                }
            }
        }

        if (str.length() == 0){
            return true;
        }

        return false;

      


            
        



    }
}
