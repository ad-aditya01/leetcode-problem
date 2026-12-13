class Solution {
    public int romanToInt(String s) {
        int result=0;
        int i=0;

        while(i<s.length()){
            if(i+1<s.length() && isSubtractivePair(s.charAt(i),s.charAt(i+1))){
                result+=getValue(s.charAt(i+1)) - getValue(s.charAt(i));

                i+=2;
            }
            else{
                result+=getValue(s.charAt(i));
                i++;
            }
        }
        return result;
        
    }
    private boolean isSubtractivePair(char a, char b){
        return (a=='I' && (b=='V' || b=='X')) ||
                (a=='X' && (b=='L' || b=='C')) ||
                (a=='C' && (b=='D' || b=='M'));
            }

            private int getValue(char ch){
                switch(ch){
                    case 'I': return 1;
                    case 'V': return 5;
                    case 'X': return 10;
                    case 'L': return 50;
                    case 'C': return 100;
                    case 'D': return 500;
                    case 'M': return 1000;
                    default: return 0;
                 }
            }
}