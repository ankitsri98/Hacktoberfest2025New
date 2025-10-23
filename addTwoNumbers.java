/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    ListNode* addTwoNumbers(ListNode* l1, ListNode* l2) {
        ListNode* a=l1;
        ListNode* b=l2;
        ListNode* head=new ListNode();
        ListNode* ans=head;
        ListNode* prev;
        int x,c,n,y,m=0;
        while(a!=NULL || b!=NULL){
            x=(a!=NULL) ? a->val: 0;
            y=(b!=NULL) ? b->val: 0;
            n=(x+y+m)%10;
            m=(x+y+m)/10;
            head->next=new ListNode(n);
            head=head->next;
            //cout<<n<<" "<<m<<endl;
            if(a!=NULL)a=a->next;
            if(b!=NULL)b=b->next;
            
        }
        if(m>0){
            head->next=new ListNode(m);
        }
        
        return ans->next;
    }
};
