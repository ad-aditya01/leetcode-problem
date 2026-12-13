// class Solution {
//     public String replaceDigits(String s) {
        
//         StringBuilder sb=new StringBuilder();
//         for(int i=0;i<s.length();i++){
//             char ch=s.charAt(i);

//             if(Character.isDigit(ch)){
//                 int x=ch-'0';
//                 char shifted=(char)(s.charAt(i-1)+x);
//                 sb.append(shifted);
//             }
//             else{
//                 sb.append(ch);
//             }
//         }
//         return sb.toString();
//     }
// }
class Solution {
    public String replaceDigits(String s) {

        char[] arr=s.toCharArray();

        for(int i=1;i<s.length();i+=2){
            int x=arr[i]-'0';
            arr[i]=(char)(arr[i-1]+x);
        }
        return new String(arr);
    }
}