class Solution {
    public String reverseVowels(String s) {
        Stack<Character> stack = new Stack<Character>();
        char[] arr = s.toCharArray();
        for(int i=0; i<arr.length; i++)
        {
            if(isVowel(arr[i]))
            {
                stack.push(arr[i]);
            }
        }
        for(int i=0; i<s.length(); i++)
        {
            if(isVowel(arr[i]))
            {
                arr[i] = stack.pop();
            }
        }
        return new String(arr); 
    }
    private boolean isVowel(char c) 
    {
        return switch (Character.toLowerCase(c)) {
            case 'a', 'e', 'i', 'o', 'u' -> true;
            default -> false;
        };
    }
}