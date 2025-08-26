// User function Template for Java

class Solution {
    static String ReFormatString(String S, int K) {
        // code here
        S = S.replaceAll("-", "").toUpperCase();
        
        int firstGroup = S.length() % K;
        
        StringBuilder sb = new StringBuilder();
        if(firstGroup > 0){
            sb.append(S.substring(0, firstGroup));
        }
        
        for(int i = firstGroup; i < S.length(); i += K){
            if(sb.length() > 0){
                sb.append("-");
            }
            sb.append(S.substring(i, i + K));
        }
        
        return sb.toString();
    }
}