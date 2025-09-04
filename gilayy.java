package finalE;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

import finalE.Culanag.Node;

public class gilayy {
	static Node head = null;
	public static Scanner sc = new Scanner(System.in);
	static Stack<Integer> myStack = new Stack<>();
	static Queue<Integer> myQueue = new LinkedList<>();
	static LinkedList<Integer> myList = new LinkedList<>();
	
	public static void main(String[] args) {
		
		while(true) {
		System.out.println("---------------------------------------------");
		System.out.println("---Choose Data Structure---\n" + 
							"[1] Stack\n"+
							"[2] Queue\n"+
							"[3] Linked List\n"+
							"[4] Circular Linked List\n"+
							"[5] Exit Program");
		System.out.println("---------------------------------------------");
		int choice = sc.nextInt();
		
		switch(choice) {
			case 1:
				StackOperation();
				break;
			case 2:
				QueueOperation();
				break;
			case 3:
				LinkedListOperation();
				break;
			case 4:
				CircularLinkedListOperation();
				break;
			case 5:
				System.out.println("Exiting Program!");
				return;
			default:
				System.out.println("Wrong Input! Try Again!");
			}
		
		}	
	}
	
	public static void StackOperation(){
		while(true) {
			System.out.println("---Stack Operations---\n" + 
					"[1] Push\n"+
					"[2] Pop\n"+
					"[3] Display\n" + 
					"[4] Back to Data Structure");
			int choice = sc.nextInt();
			
			switch(choice) {
				case 1:
					System.out.println("Enter a Value to Stack");
					int value = sc.nextInt();
					myStack.push(value);
					System.out.println("Pushed: " + value );
					break;
				case 2:
					 if (!myStack.isEmpty()) {
	                     System.out.println("Popped: " + myStack.pop());
	                 } else {
	                     System.out.println("Stack is empty.");
	                 }
	                 break;
				case 3:
					 System.out.print("Stack contents: ");
					 for (int i = 0; i < myStack.size(); i++) {
						 System.out.print(myStack.get(i) + " | ");
					 		}
					 System.out.println();
					 break;
				case 4:
					return;
				default:
					System.out.println("Invalid Input");
				
			}
		}
		
		
	}
	public static void QueueOperation(){
		while(true) {
			System.out.println("---Queue Operations---\n" + 
					"[1] Enqueue\n"+
					"[2] Dequeue\n"+
					"[3] Display\n"+ 
					"[4] Back to Data Structure");
			int choice = sc.nextInt();
		switch (choice) {
             case 1:
                 System.out.print("Enter value to enqueue: ");
                 int val = sc.nextInt();
                 myQueue.add(val);
                 System.out.println("Enqueued:"  + val);
                 break;
             case 2:
                 if (!myQueue.isEmpty()) {
                     System.out.println("Dequeued: " + myQueue.remove());
                 } else {
                     System.out.println("Queue is empty.");
                 }
                 break;
             case 3:
                 System.out.print("Queue contents: ");
                 for (int item : myQueue) {
                     System.out.print(item + " | ");
                 }
				 System.out.println();
                 break;
             case 4:
                 return;
             default:
                 System.out.println("Invalid choice.");
			 }
		}
	}
	public static void LinkedListOperation(){
		while(true) {
			System.out.println("---Linked List Operations---\n" + 
					"[1] Insert at End\n"+
					"[2] Delete at Beginning\n"+
					"[3] Display\n"+ 
					"[4] Back to Data Structure");
			int choice = sc.nextInt();
			switch (choice) {
	        case 1:
	            System.out.print("Enter value to insert: ");
	            int value = sc.nextInt();
	            myList.addLast(value);
	            System.out.println("Inserted at end: " + value);
	            break;
	        case 2:
	            if (!myList.isEmpty()) {
	                System.out.println("Deleted from beginning: " + myList.removeFirst());
	            } else {
	                System.out.println("List is Empty!");
	            }
	            break;
	        case 3:
	            System.out.print("Linked List contents: ");	        	            
	            for (int i = 0; i < myList.size(); i++) {
					 System.out.print(myList.get(i) + " | ");
				 		}
				 System.out.println();
	            break;
	        case 4:
	            return;
	        default:
	            System.out.println("Invalid choice.");
			}
		}
		
	}
	public static void CircularLinkedListOperation(){
		while(true) {
			System.out.println("---Circular Linked List Operations---\n" + 
					"[1] Insert\n"+
					"[2] Delete \n"+
					"[3] Display\n"+ 
					"[4] Back to Data Structure");
			int choice = sc.nextInt();
			
			switch (choice) {
            case 1:
                System.out.print("Enter value to insert: ");
                int value = sc.nextInt();
                insertCircular(value);
                System.out.println("Inserted " + value);
                break;
            case 2:
                deleteCircular();
                break;
            case 3:
                displayCircular();
                break;
            case 4:
                head = null; 
                return;
            default:
                System.out.println("Invalid choice.");
			}
		}	
	}
	static void insertCircular(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {
            Node temp = head;
            while (temp.next != head) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.next = head;
        }
    }

    static void deleteCircular() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        if (head.next == head) {
            System.out.println("Deleted: " + head.data);
            head = null;
            return;
        }

        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }

        System.out.println("Deleted: " + head.data);
        temp.next = head.next;
        head = head.next;
    }

    static void displayCircular() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        System.out.print("Circular Linked List contents: ");
        Node temp = head;
        do {
            System.out.print(temp.data + " | ");
            temp = temp.next;
        } while (temp != head);
        System.out.println();
    }
}
