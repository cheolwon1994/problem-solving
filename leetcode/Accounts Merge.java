class Solution {
    int[] par;

    public int findPar(int x){
        if(par[x]==x) return x;
        return par[x] = findPar(par[x]);
    }

    public void union(int a, int b){
        int pa = findPar(a);
        int pb = findPar(b);

        if(pa==pb) return;

        if(pa<pb) {
            par[pb] = pa;
        } else {
            par[pa] = pb;
        }
    }

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int len = accounts.size();
        par = new int[len];
        for(int i=0;i<len;i++){
            par[i]=i;
        }
        Map<String, Integer> parentMap = new HashMap<>();

        for(int i=0;i<len;i++){
            String name = accounts.get(i).getFirst();
            for(int j=1;j<accounts.get(i).size();j++){
                String email = accounts.get(i).get(j);
                Integer ancestor = parentMap.get(email);
                if(ancestor==null) {
                    parentMap.put(email, i);
                } else {
                    union(i, ancestor);
                }
            }
        }

        List<List<String>> answer = new ArrayList<>();
        Map<Integer, List<String>> groups = new HashMap<>();
        for(Map.Entry<String, Integer> m : parentMap.entrySet()){
            String email = m.getKey();
            int parent = findPar(m.getValue());
            groups.computeIfAbsent(parent, k -> new ArrayList<>()).add(email);
        }

        for(Map.Entry<Integer, List<String>> m : groups.entrySet()){
            int parent = m.getKey();
            String name = accounts.get(parent).getFirst();

            List<String> li = m.getValue();
            Collections.sort(li);
            li.addFirst(name);

            answer.add(li);
        }

        return answer;
    }
}