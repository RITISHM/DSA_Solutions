class WordDictionary {
    WordDictionary[] children;
    boolean eow;

    public WordDictionary() {
        this.children = new WordDictionary[26];
    }
    
    public void addWord(String word) {
        int n = word.length();
        WordDictionary curr = this;

        for(int i = 0; i < n; i++){
            char c = word.charAt(i);
            int loc = c - 'a';

            if(curr.children[loc] == null) curr.children[loc] = new WordDictionary();
            curr = curr.children[loc]; 
        }
        curr.eow = true;
    }
    
    public boolean search(String word) {
        WordDictionary curr = this;

        for (int i = 0; i < word.length(); i++){
            char c = word.charAt(i);
            if(c == '.'){
               
                for(WordDictionary next : curr.children){
                    if(next == null) continue;
                    boolean res = next.search(word.substring(i+1, word.length()));
                    if(res) return true;
                }
                return false;
            }

            int idx = c - 'a';
            if(curr.children[idx] == null) return false;
            curr = curr.children[idx];
        }

        return curr.eow;
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */