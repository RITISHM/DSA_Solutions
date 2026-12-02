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

        public void suggest(String key, List<List<String>> res){
            Trie curr = this;
            String currStr= "";
            boolean found = true;
            for(char c : key.toCharArray()){
                List<String> item = new ArrayList<>();
                currStr += c;
                if(found){
                    int idx = c - 'a';
                    if (curr.children[idx] == null) found = false ;

                    else{
                        curr = curr.children[idx];
                        curr.suggestThree(currStr, item);
                    }
                }
                res.add(item);
            }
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
        Arrays.sort(products);
        for (String s : products) trie.insert(s);

        List<List<String>> res = new ArrayList<>();

        trie.suggest(searchWord, res);
        return res;
    }
}