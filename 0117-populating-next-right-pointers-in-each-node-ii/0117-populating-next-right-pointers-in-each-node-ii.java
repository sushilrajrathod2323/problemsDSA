/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
         if (root==null)
            return root;
        
        Queue<Node> que = new LinkedList<>();
        que.add(root);
        while(que.size()!=0)
        {
            int n=que.size();
            Node arr[]=new Node[n];
            for(int i=0;i<n;i++)
            {
                Node curr=que.poll();
                arr[i]=curr;
                if(curr.left!=null)
                   que.add(curr.left);
                
                if(curr.right!=null)
                    que.add(curr.right);
            }
            for(int i=0;i<n;i++)
            {
                if(i!=n-1)
                    arr[i].next=arr[i+1];
                else
                    arr[i].next=null;
            }
        }

        return root;
    }
}