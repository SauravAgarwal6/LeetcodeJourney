class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        int count = 0;
        for(int i = 0 ; i < s.length() ; i++){
            if(freq[s.charAt(i) - 'a'] == 0){
                count++;
            }
            freq[s.charAt(i) - 'a']++;
        }
        Arrays.sort(freq);
        if(count <= k) return 0;
        int delete  = 0 ; 
        int findTotalRemove = count - k;
        for(int i = 0 ; i < 26 && findTotalRemove > 0  ; i++){
            if(freq[i] > 0){
                delete+= freq[i];
                findTotalRemove--;
            }
        }
        return delete;
    }
}