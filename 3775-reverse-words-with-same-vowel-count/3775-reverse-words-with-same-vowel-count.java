class Solution {
    public String reverseWords(String s) {
        String[] words=s.split(" ");
        String str=words[0];
        int count=0;
        for(char c:str.toCharArray())
        {
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
            {
                count++;
            }
        }

        for(int i=1;i<words.length;i++)
        {
            String word=words[i];
            int count1=0;
            for(char c:word.toCharArray())
            {
                if(c=='a'|| c=='e'||c=='i'||c=='o'||c=='u')
                {
                    count1++;
                }
            }

            if(count1==count)
            {
                StringBuilder rev=new StringBuilder(word).reverse();
                words[i]=rev.toString();
            }
        }

        StringBuilder ans=new StringBuilder();
        for(int i=0;i<words.length;i++)
        {
            if(i!=words.length-1)
            {
                ans.append(words[i]);
                ans.append(" ");
            }
            else
            {
                ans.append(words[i]);
            }
        }

        return ans.toString();
    }
}