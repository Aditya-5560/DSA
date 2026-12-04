class Solution {
public:
    int firstMatchingIndex(string s) {
        int ptr1 = 0;
        int ptr2 = s.length()-1;

        while(ptr1 <= ptr2)
        {
            if(s[ptr1] == s[ptr2])
            {
                return ptr1;
            }
            ptr1++;
            ptr2--;
        }

        return -1;
    }
};