class Solution {
    class Trie{
        Trie[] children;
        boolean eow;

        public Trie(){
            children = new Trie[26];
        }

        public void insert(String word){
            Trie curr = this;
            for(char c : word.toCharArray()){
                int idx = c - 'a';
                if (curr.children[idx] == null) curr.children[idx] = new Trie();
                curr = curr.children[idx];
            }
            curr.eow = true;
        }

        public void suggest(String key, List<String> res){
            Trie curr = this;

            for(char c : key.toCharArray()){
                int idx = c - 'a';
                if (curr.children[idx] == null) return;
                curr = curr.children[idx];
            }

            curr.suggestThree(key, res);
        }

        public void suggestThree(String currStr, List<String> res){
            if(this.eow) res.add(currStr);

            for (int i = 0; i < 26 && res.size() < 3; i++){
                Trie child = this.children[i];
                char c =(char) (i +'a');
                if(child == null) continue;
                child.suggestThree(currStr+c, res);
            }

        }
    } 

    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        Trie trie = new Trie();

        for (String s : products) trie.insert(s);

        List<List<String>> res = new ArrayList<>();

        for (int i = 1; i <= searchWord.length(); i++){
            List<String> item = new ArrayList<>();
            String key = searchWord.substring(0,i);
            trie.suggest(key, item);
            res.add(item);
        }
        return res;
    }
}