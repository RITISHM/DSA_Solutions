class Trie {
    Trie[] children;
    boolean eow;

    public Trie() {
        this.children = new Trie[26];
    }
    
    public void insert(String word) {
        Trie curr = this;
        for (int i = 0; i <= word.length(); i++){
            if(i == word.length()){
                curr.eow = true;
                continue;
            }
            char c = word.charAt(i);
            int loc = c - 'a';

            if(curr.children[loc] == null) curr.children[loc] = new Trie();
            curr = curr.children[loc];
        }  

    }
    
    public boolean search(String word) {
        Trie curr = this;
        for (int i = 0; i < word.length(); i++){
            char c = word.charAt(i);
            int loc = c - 'a';

            if(curr.children[loc] == null) return false;
            curr = curr.children[loc];
        }
        return curr.eow;
    }
    
    public boolean startsWith(String prefix) {
        Trie curr = this;
        for (int i = 0; i < prefix.length(); i++){
            
            char c = prefix.charAt(i);
            int loc = c - 'a';

            if(curr.children[loc] == null) return false;
            curr = curr.children[loc];
        } 
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */