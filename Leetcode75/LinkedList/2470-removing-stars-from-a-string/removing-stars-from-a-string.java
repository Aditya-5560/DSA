class Solution {
    public String removeStars(String s) {
        Stack<Character> stack = new Stack<Character>();
        for(int i=0; i<s.length(); i++)
        {
            if(s.charAt(i) == '*')
            {
                stack.pop();
            }
            else
            {
                stack.push(s.charAt(i));
            }
        }
        char str[] = new char[stack.size()];
        int i = 0;
        for(char ch : stack)
        {
            str[i] = ch;
            i++; 
        }
        return new String(str);
    }
}