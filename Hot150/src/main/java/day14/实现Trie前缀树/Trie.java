package day14.实现Trie前缀树;

import java.util.HashSet;

class Trie1 {

    HashSet<String> trie;

    public Trie1() {
        trie = new HashSet<>();
    }
    
    public void insert(String word) {
        trie.add(word);
    }
    
    public boolean search(String word) {
        return trie.contains(word);
    }
    
    public boolean startsWith(String prefix) {
        for (String s : trie) {
            if (s.startsWith(prefix)) {
                return true;
            }
        }
        return false;
        
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */

class Trie {

  private final Trie[] children;
  private boolean isEnd;
  public Trie() {
    children = new Trie[26];
    isEnd = false;
  }
  public void insert(String word) {
      Trie node = this;
      for (int i = 0; i < word.length(); i++) {
          char ch = word.charAt(i);
          if (node.children[ch - 'a'] == null) {
              node.children[ch - 'a'] = new Trie();
          }
          node = node.children[ch - 'a'];
      }
      node.isEnd = true;
  }

  public boolean search(String word) {
      Trie node = searchPrefix(word);
      return node != null && node.isEnd;
  }

  public boolean startsWith(String prefix) {
      return searchPrefix(prefix) != null;
  }

    private Trie searchPrefix(String word) {
        Trie node = this;
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (node.children[ch - 'a'] == null) {
                return null;
            }
            node = node.children[ch - 'a'];
        }
        return node;
    }


}

