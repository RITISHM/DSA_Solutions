class Solution {
    class Trie {
        private List<String> suggest = new ArrayList<>(3);
        private Trie[] children = new Trie[26];

        public void add(String word) {
            var current = this;

            for (int i = 0; i < word.length(); i++) {
                var idx = word.charAt(i) - 'a';

                if (current.children[idx] == null)
                    current.children[idx] = new Trie();

                current = current.children[idx];

                // assumes insertions in order & no duplicate words
                if (current.suggest.size() < 3)
                    current.suggest.add(word);
            }
        }

        public List<List<String>> suggest(String word) {
            var result = new ArrayList<List<String>>();
            var current = this;

            for (int i = 0; i < word.length(); i++) {
                if (current != null)
                    current = current.children[word.charAt(i) - 'a'];

                result.add(current == null ? List.of() : current.suggest);
            }

            return result;
        }
    }


    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        var trie = new Trie();
        Arrays.sort(products);

        for (var p : products)
            trie.add(p);

        return trie.suggest(searchWord);        
    }
}