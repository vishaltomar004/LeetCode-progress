/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func mergeTwoLists(list1 *ListNode, list2 *ListNode) *ListNode {
    t1 := list1
    t2 := list2
    head := &ListNode{0, nil,}
     temp := head

for t1 != nil && t2 != nil {
     v1 := t1.Val
     v2 := t2.Val
      if v1 < v2 {
        newNode := &ListNode{v1 , nil} 
        temp.Next = newNode
        temp = temp.Next
        t1 = t1.Next
      } else if v2 < v1 {
           newNode :=  &ListNode{v2,nil ,}
                temp.Next = newNode
                temp = temp.Next
                t2 = t2.Next
      } else {
 n1 := &ListNode{v1,nil}
                 n2 :=  &ListNode{v2,nil}
                temp.Next = n1
                temp = temp.Next
                temp.Next = n2
                temp = temp.Next
                t1 = t1.Next
                t2 = t2.Next
      }
}

if t1 != nil {
    temp.Next  = t1
}

if t2 != nil {
    temp.Next = t2
}

        return head.Next;

    
}



    