
class Trie {
    class TrieNode
    {
        TrieNode trieNode[]=new TrieNode[26];
        boolean value=false;
    }
    TrieNode root;
    public Trie() {
       root=new TrieNode();   
    }
    
    public void insert(String word) {
        TrieNode curr=root;
        for(char ch:word.toCharArray())
        {
            int index=ch-'a';
            if(curr.trieNode[index]==null)
            {
                curr.trieNode[index]=new TrieNode();
            }
            curr=curr.trieNode[index];
        }

        curr.value=true;
    }
    
    public boolean search(String word) {
        TrieNode curr=root;
        for(char ch:word.toCharArray())
        {
            int index=ch-'a';
            if(curr.trieNode[index]==null)
            {
                return false;
            }
            curr=curr.trieNode[index];
        }

        return curr.value;
    }
    
    public boolean startsWith(String prefix) {
        TrieNode curr=root;
        for(char ch:prefix.toCharArray())
        {
            int index=ch-'a';
            if(curr.trieNode[index]==null)
            {
                return false;
            }
            curr=curr.trieNode[index];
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