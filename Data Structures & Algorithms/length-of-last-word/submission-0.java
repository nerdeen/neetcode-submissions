class Solution {
    public int lengthOfLastWord(String s) {
        String reversedS=new StringBuilder(s).reverse().toString();
        boolean firstChar=false;
        int len=0;
        for(char c:reversedS.toCharArray()){
            if (c!=' '){
                firstChar=true;
            }
            if(firstChar&&c!=' '){
                len++;
            }
            else if (firstChar&&c==' '){
                return len;
            }
            
        }
        return len;
    }
}