class Solution {
    public String addBinary(String a, String b) {
        int aidx = a.length()-1;
        int bidx = b.length()-1;
        int acc = 0;
        StringBuilder answer = new StringBuilder();

        while(aidx>=0 || bidx>=0) {
            if(aidx<0) {
                while(bidx>=0) {
                    char c = b.charAt(bidx);
                    int num = c == '0'?0:1;
                    int sum = acc+num;
                    acc = sum/2;
                    answer.append(sum%2);
                    bidx--;
                }

                break;
            }
            if(bidx<0) {
                while(aidx>=0) {
                    char c = a.charAt(aidx);
                    int num = c == '0'?0:1;
                    int sum = acc+num;
                    acc = sum/2;
                    answer.append(sum%2);
                    aidx--;
                }
                break;
            }

            char ac = a.charAt(aidx);
            char bc = b.charAt(bidx);
            int aNum = ac =='0'?0:1;
            int bNum = bc =='0'?0:1;

            int sum = aNum+bNum+acc;
            acc = sum/2;
            answer.append(sum%2);
            aidx--;
            bidx--;
        }
        if(acc>0) {
            answer.append(acc);
        }
        return answer.reverse().toString();
    }
}