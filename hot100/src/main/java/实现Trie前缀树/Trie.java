package 实现Trie前缀树;

class Trie {
    Trie[] childrens;
    boolean end;


    public Trie() {
        childrens = new Trie[26];
        end = false;
    }

    public void insert(String word) {
        char[] charArray = word.toCharArray();
        Trie node = this;
        for (char c : charArray) {
            int index = c - 'a';
            if (node.childrens[index] == null) {
               node.childrens[index] = new Trie();
            }
            node = node.childrens[index];
        }
        node.end = true;

    }

    public boolean search(String word) {
        Trie trie = preSearch(word);
        return trie != null && trie.end;

    }

    public boolean startsWith(String prefix) {
        return preSearch(prefix) !=null;
    }

    private Trie preSearch(String word) {

        Trie node = this;
        char[] charArray = word.toCharArray();
        for (char c : charArray) {
            int index = c - 'a';
            if (node.childrens[index] == null) {
                return null;
            }
            node = node.childrens[index];
        }
        return node;


    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */