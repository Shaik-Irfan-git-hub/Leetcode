class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        int[] frq=new int[26];
        for(int i=0;i<n;i++){
            frq[s.charAt(i)-'a']++;
        }
        Arrays.sort(frq);
        int cnt=0;
        for(int i=0;i<26;i++){
            if(frq[i]!=0){
                cnt++;
            }
        }
        if(cnt<=k) return 0;
        int del=0;
        for(int i=0;i<26;i++){
            if(frq[i]!=0){
                del+=frq[i];
                cnt--;
                if(cnt==k) return del;
            }
        }
        return 0;

    }
}