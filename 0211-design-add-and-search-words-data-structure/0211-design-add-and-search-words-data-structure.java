
class TrieNode
{
    TrieNode[] trie = new TrieNode[27];
    boolean isEnd;
}

class WordDictionary {

    TrieNode root = new TrieNode();

    public WordDictionary() {

    }

    public void addWord(String word) {
        TrieNode curr = root;

        for(char c : word.toCharArray())
        {
            int index = (c == '.') ? 26 : c - 'a';

            if(curr.trie[index] == null)
            {
                curr.trie[index] = new TrieNode();
            }

            curr = curr.trie[index];
        }

        curr.isEnd = true;
    }

    public boolean search(String word) {
        return search(root, word, 0);
    }

    public boolean search(TrieNode curr, String word, int i)
    {
        if(i == word.length())
            return curr.isEnd;

        char c = word.charAt(i);

        if(c == '.')
        {
            for(int j = 0; j < 27; j++)
            {
                if(curr.trie[j] != null &&
                   search(curr.trie[j], word, i + 1))
                    return true;
            }

            return false;
        }

        int index = c - 'a';

        if(curr.trie[index] == null)
            return false;

        return search(curr.trie[index], word, i + 1);
    }
}
