class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] alphaCnt = new int[26];
        for(int i=0;i<s1.length();i++){
            char c = s1.charAt(i);
            alphaCnt[c-'a']++;
        }
        int l=0;
        int r=0;
        while(l<=r && r<=s2.length()){
            if(r-l==s1.length()){
                return true;
            }
            if(r==s2.length()) break;

            char c = s2.charAt(r);
            int idx = c-'a';
            if(alphaCnt[idx]>0) {
                alphaCnt[idx]--;
                r++;
            } else {
                while(l<r){
                    char sc = s2.charAt(l);
                    alphaCnt[sc-'a']++;
                    l++;
                    if(sc==c) {
                        break;
                    }
                }

                //현재 알파벳이 포함되는지 확인
                if(alphaCnt[idx]>0) {
                    alphaCnt[idx]--;
                    r++;
                } else {
                    r++;
                    l = r;
                }
            }
        }
        return false;
    }
}