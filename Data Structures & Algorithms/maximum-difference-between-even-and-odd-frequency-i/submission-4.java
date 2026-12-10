class Solution {
    public int maxDifference(String s) {
        int [] freq=new int[26];
        int maxEven=s.length();
        int maxOdd=0;
        int evenPlace=0;
        int oddPlace=0;
        for (int i=0;i<s.length();i++){
            int place =s.charAt(i)-'a';
            freq[place]++;
        }
        for(int i=0;i<26;i++){
            if (freq[i]%2==0 &&freq[i]>0){
                
                maxEven=Math.min(maxEven,freq[i]);
            }
            else{
                
                maxOdd=Math.max(maxOdd,freq[i]);
            }
        }
        return maxOdd-maxEven;
    }
}