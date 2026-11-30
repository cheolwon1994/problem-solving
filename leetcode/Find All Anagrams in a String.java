class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> li = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();     //distinct alpha in p
        int[] pCnt = new int[26];       //lowercase alpha in p
        int[] sCnt = new int[26];       //lowercase alpha in s's substring

        //init pCnt
        for(int i=0;i<p.length();i++){
            char c = p.charAt(i);
            pCnt[c-'a']++;
            set.add(c-'a');
        }
        int l=0;
        int r=0;
        while(l<=r && r<s.length()){
            char c = s.charAt(r);
            int idx = c-'a';

            //check if p contains c;
            if(!set.contains(idx)) {
                //move l, r to r+1
                while(l<r){
                    char lc = s.charAt(l);
                    sCnt[lc-'a']--;
                    l++;
                }
                l++;
                r++;
                continue;
            }

            //check if s has enough c
            if(sCnt[idx]==pCnt[idx]) {
                while(l<=r){
                    char lc = s.charAt(l);
                    sCnt[lc-'a']--;
                    l++;
                    if(lc==c){
                        break;
                    }
                }
            }

            //increase sCnt
            sCnt[idx]++;

            //check if all same
            boolean success = true;
            for(int num: set){
                if(sCnt[num]!=pCnt[num]){
                    success=false;
                    break;
                }
            }
            if(success){
                li.add(l);
            }
            r++;
        }
        return li;
    }
}