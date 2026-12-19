class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        int index = 0;

        for(String word : words)
        {
            if((index + word.length()) > s.length())
                return false;

            for(int i = 0; i < word.length(); i++)
            {
                if(s.charAt(index + i) != word.charAt(i))
                    return false;
            }

            index += word.length();

            if(index == s.length())
                return true;
        }
        return false;
    }
}