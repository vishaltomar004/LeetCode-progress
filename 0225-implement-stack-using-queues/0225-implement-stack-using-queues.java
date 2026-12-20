class MyStack {
Queue<Integer> q1;
Queue<Integer> q2;

    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }
    
    public void push(int x) {

        if(q1.size() ==0 && q2.size()==0){
            q1.add(x);
            return ;
        } 

         if(q1.size() !=0){
            q1.add(x);
            return;
         }
              if(q2.size() !=0){
                q2.add(x);
                return;
              }
    }
    
    public int pop() {
        
        if(q1.size() == 0 && q2.size()==0 ){
   return -1;
        } else if(q1.size() == 0 ){
             while(q2.size() !=1){
                 q1.add(q2.poll());
             }
             return q2.poll();
        }  else {
           while(q1.size() !=1){
                 q2.add(q1.poll());
             }
             return q1.poll(); 
        }
    }
    
    public int top() {
         if(q1.size() == 0 && q2.size()==0 ){
   return -1;
        } else if(q1.size() == 0 ){
             while(q2.size() !=1){
                 q1.add(q2.poll());
             }
             int x = q2.poll();
              q1.add(x);
             return x;
        }  else {
           while(q1.size() !=1){
                 q2.add(q1.poll());
             }
             int x = q1.poll();
              q2.add(x);
             return x; 
        }
    }
    
    public boolean empty() {
        
        if(q1.isEmpty() && q2.isEmpty()){
            return true;
        }
        return false;
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */