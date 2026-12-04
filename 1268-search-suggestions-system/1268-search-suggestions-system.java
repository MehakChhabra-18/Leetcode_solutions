class TrieNode
{
    TrieNode[] children=new TrieNode[26];
    boolean isEnd;
    String word;
}
class Solution {
    TrieNode root=new TrieNode();
    public void insert(String word)
    {
        TrieNode curr=root;
        for(char ch:word.toCharArray())
        {
            int index=ch-'a';
            if(curr.children[index]==null)
            {
                curr.children[index]=new TrieNode();
            }
            curr=curr.children[index];
        }
        curr.isEnd=true;
        curr.word=word;
    }

    public void dfs(TrieNode node,List<String> ans)
    {
        if(node==null || ans.size()==3) return;
        if(node.isEnd) ans.add(node.word);
        for(int i=0;i<26;i++)
        {
            if(node.children[i]!=null)
            {
                dfs(node.children[i],ans);
            }

            if(ans.size()==3) return;
        }
    }
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        Arrays.sort(products);
        for(String word:products)
        {
            insert(word);
        }

        List<List<String>> result=new ArrayList<>();
        TrieNode curr=root;
        for(char ch:searchWord.toCharArray())
        {
            int index=ch-'a';
            if(curr!=null)
            {
                curr=curr.children[index];
            }
            List<String> ans=new ArrayList<>();
            if(curr!=null)
            {
                dfs(curr,ans);
            }
            result.add(ans);
        }
        return result;
        
    }
}