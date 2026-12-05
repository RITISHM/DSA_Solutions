class Solution {
    class Trie{
        Trie[] children;
        boolean eow;
        String val;
        public Trie(){
            this.children = new Trie[26];
        }

        void insert(String word){
            Trie curr = this;

            for(char c : word.toCharArray()){
                int idx = c - 'a';
                if(curr.children[idx] == null) curr.children[idx] = new Trie();
                curr = curr.children[idx];
            }
            curr.eow = true;
            curr.val = word;
        }
        String search(String word){
            Trie curr = this;
            for(char c :word.toCharArray()){
                int idx = c - 'a';
                if(curr.children[idx] == null) return word;
                curr= curr.children[idx];
                if(curr.eow) return curr.val;
            }
            return word;
        }
        
    }
    public String replaceWords(List<String> dictionary, String sentence) {
        Trie root = new Trie();
        for(String word : dictionary) root.insert(word);

        String[] line = sentence.split(" ");

        for(int i = 0; i < line.length; i++){
            line[i] = root.search(line[i]);
        }

        return String.join(" ", line);
    }
}