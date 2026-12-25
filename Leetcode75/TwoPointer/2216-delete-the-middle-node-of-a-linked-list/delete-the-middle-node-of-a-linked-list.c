/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
int Count(struct ListNode* head)
{
    int iCount = 0;
    while(head != NULL)
    {
        iCount++;
        head = head -> next;
    }
    return iCount;
}
struct ListNode* deleteMiddle(struct ListNode* head) {
    if(head == NULL)
    {
        return head;
    }
    if(head -> next == NULL)
    {
        free(head);
        return NULL;
    }
    struct ListNode* temp = head;
    struct ListNode* target = NULL;
    int iCount = Count(head);
    for(int i=0; i < iCount/2 - 1; i++)
    {
        temp = temp -> next;
    }
    target = temp -> next;
    temp -> next = temp -> next -> next;
    free(target);
    return head;
}
