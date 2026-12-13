class Solution {
    public String replaceDigits(String s) {
        
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);

            if(Character.isDigit(ch)){
                int x=ch-'0';
                char shifted=(char)(s.charAt(i-1)+x);
                sb.append(shifted);
            }
            else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}