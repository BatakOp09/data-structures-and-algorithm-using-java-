public class linkedinsert {
    node head;
    class node{
        int data;
        node next;
        node(int d){
            data =d;
            next = null;
        }
    }
    //insert at the end of the linkedList
    public void insertAtend(int newData){
        node n = new node (newData);
        //if linked list is empty
        if(head == null){
            head = new node(newData);
            return;
        }
        n.next = null;
        //if linked list not empty
        node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = n;
        return ;
    }
    //insert at the beginning
    public void insertAtbegin(int newData){
        node n1 = new node(newData);
        //if linked list is empty
        if(head == null){
            head = new node(newData);
            return;
        }
        else{
            n1.next = head;
            head = n1;
        }
    }
    //insert at any position in a linkedList
    public void insertAfter(node prevnode , int newData){
        if(prevnode == null){
            System.out.println("cannot insert anything after prevnode");
        }
        node n2 = new node(newData);
        n2.next = prevnode.next;
        prevnode.next = n2;
    }
    // implementation of deletion of a node in linkedList
    void deleteNode(int pos){
        node temp = head;
        //deletion at the beginning of the linkedList
        if(pos == 0){
            head = temp.next;
            return;
        }
        for(int i=0; temp!=null && i< pos-1;i++){
            temp = temp.next;
        }
        if(temp == null && temp.next == null){
            return;
        }
        temp.next = temp.next.next;
    }
    // reversing a linkedList  iteratively method
    public void reverseLL(){
        node nextptr = null;
        node curr = head;
        node prev = null ;

        while(curr != null){
            nextptr = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextptr;
        }
        head = prev;
        return;
    }
    //reversing the linkedList by recursive method
    public void reverse(node curr, node prev,node nxt){
        if(curr == null){
            head = prev;
            return;
        }
        else{
            nxt = curr.next;
            curr.next = prev;
            prev= curr;
            curr = nxt;
            reverse(curr,prev,nxt);
        }
    }
    public void MiddleLinkedlist(){
        node slow = head;
        node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println("the middle node of the linked list is "+ slow.data);
    }
    //floyd's cycke detection algorithm for loop detection in  LinkedList
    public void detection(){
        node slow = head;
        node fast = head;
        int flag = 0;

        while(slow != null && fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next.next;
            if(slow == fast){
                flag =1 ;
                break;
                
            }
            }
        if(flag == 1){
            System.out.println("loop is detected");
        }
        else{
            System.out.println("loop is not detected");
        }
    }
    //display the linkedList
    public void display(){
        node temp = head;
        while(temp!= null){
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        linkedinsert list = new linkedinsert();
        list.insertAtend(1);
        list.insertAtend(2);
        list.display();

        System.out.println();

        System.out.println("enter node after 2");

        list.insertAtend(3);
        list.display();
        System.out.println();
        System.out.println("insert node at the beginning");
        list.insertAtbegin(10);
        list.display();
        System.out.println();
        System.out.println("enter node after 1");
        list.insertAfter(list.head.next, 20);
        list.display();
        System.out.println();

        // list.deleteNode(3);
        // list.display();
        // System.out.prinln();

        System.out.println("the reverse the above linked list");
        list.reverseLL();
        list.display();
        System.out.println();


        System.out.println("reverse the linkedList recursively");
        list.reverse(list.head, null, null);
        list.display();
        System.out.println();

        list.MiddleLinkedlist();
        System.out.println("detection of loops in a linkedList");


        //creating a circular linkedList
        node temp = list.head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = list.head;
        list.detection();


    }
}
