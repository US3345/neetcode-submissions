class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> map= new HashMap<>();
        int l=0;
        int r=0;
        int maxi=0;
        while(r< s.length()){
            char ch = s.charAt(r);
            map.put(ch,map.getOrDefault(ch,0)+1);
            int mf =0;
            for(int v: map.values()){
                mf = Math.max(mf,v);
            }
            while(((r-l+1)-mf)>k){
                char c = s.charAt(l);
                map.put(c,map.get(c)-1);
                if(map.get(c)==0){
                    map.remove(c);
                }
                l++;
            }
            maxi = Math.max(maxi,(r-l+1));
            r++;

        }
        return maxi;
    }
}
