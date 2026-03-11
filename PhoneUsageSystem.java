import java.util.*;

/*
Smartphone Addiction & Well-Being System
DSA Mini Project

CO1 : Searching and Sorting Algorithms
CO2 : Abstract Data Types using Arrays and Linked List
CO3 : Stack and Queue
CO4 : HashMap using Java Collections
*/

class Student {

    String name;
    int age;
    int limit;

    // CO2 : Array used as ADT to store weekly phone usage
    int usage[] = new int[7];

    Student(String name,int age,int limit){
        this.name=name;
        this.age=age;
        this.limit=limit;
    }

}


// CO2 : Node class for Linked List
class Node{

    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }

}


public class PhoneUsageSystem {

    static Scanner sc=new Scanner(System.in);

    // Head of Linked List
    static Node head=null;


    // CO2 : Insert usage into Linked List
    static void insertUsage(int value){

        Node newNode=new Node(value);

        if(head==null){
            head=newNode;
        }
        else{

            Node temp=head;

            while(temp.next!=null){
                temp=temp.next;
            }

            temp.next=newNode;
        }

    }


    // CO2 : Traversing Linked List
    static void displayList(){

        Node temp=head;

        System.out.println("\nLinked List Data (Daily Usage)");

        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }

        System.out.println("NULL");

    }


    // CO1 : Bubble Sort algorithm to sort usage data
    static void bubbleSort(int arr[]){

        for(int i=0;i<arr.length-1;i++){

            for(int j=0;j<arr.length-i-1;j++){

                if(arr[j] > arr[j+1]){

                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;

                }

            }

        }

    }


    // CO1 : Linear Search algorithm
    static int linearSearch(int arr[],int key){

        for(int i=0;i<arr.length;i++){

            if(arr[i]==key){
                return i;
            }

        }

        return -1;

    }


    public static void main(String[] args){

        System.out.println("SMARTPHONE ADDICTION & WELL-BEING SYSTEM");

        System.out.print("Enter Student Name : ");
        String name=sc.nextLine();

        System.out.print("Enter Age : ");
        int age=sc.nextInt();

        System.out.print("Enter Daily Phone Limit (hours) : ");
        int limit=sc.nextInt();

        Student s=new Student(name,age,limit);


        String days[]={"Mon","Tue","Wed","Thu","Fri","Sat","Sun"};

        System.out.println("\nEnter Phone Usage For 7 Days");

        for(int i=0;i<7;i++){

            System.out.print(days[i]+" : ");
            int hours=sc.nextInt();

            s.usage[i]=hours;

            // Store usage in Linked List
            insertUsage(hours);

        }


        System.out.println("\n----- STUDENT DETAILS -----");

        System.out.println("Name : "+s.name);
        System.out.println("Age : "+s.age);
        System.out.println("Daily Limit : "+s.limit+" hours");


        System.out.println("\n----- WEEKLY USAGE -----");

        for(int i=0;i<7;i++){

            System.out.println(days[i]+" : "+s.usage[i]+" hours");

        }


        // Show change in usage
        System.out.println("\n----- DAILY CHANGE -----");

        for(int i=1;i<7;i++){

            int change=s.usage[i]-s.usage[i-1];

            System.out.println(days[i]+" change : "+change+" hours");

        }


        // CO3 : Stack used to store alerts if usage exceeds limit
        Stack<String> alerts=new Stack<>();

        for(int i=0;i<7;i++){

            if(s.usage[i] > s.limit){
                alerts.push(days[i]+" : Limit Exceeded");
            }

        }


        System.out.println("\n----- ALERTS -----");

        if(alerts.isEmpty()){
            System.out.println("No limit exceeded");
        }
        else{

            while(!alerts.isEmpty()){
                System.out.println(alerts.pop());
            }

        }


        // CO3 : Queue used for system tasks
        Queue<String> tasks=new LinkedList<>();

        tasks.add("Generate Weekly Report");
        tasks.add("Send Notification to Parent");
        tasks.add("Store Usage Data");


        System.out.println("\n----- SYSTEM TASKS -----");

        while(!tasks.isEmpty()){
            System.out.println(tasks.remove());
        }


        // CO4 : HashMap used to store student name and phone limit
        HashMap<String,Integer> data=new HashMap<>();

        data.put(s.name,s.limit);

        System.out.println("\nHashMap Data : "+data);


        // Sorting usage data
        int sorted[]=s.usage.clone();

        bubbleSort(sorted);

        System.out.println("\n----- SORTED USAGE -----");

        for(int x:sorted){
            System.out.print(x+" ");
        }


        // Searching example
        int searchValue=sorted[3];

        int position=linearSearch(sorted,searchValue);

        System.out.println("\n\nSearch result index : "+position);


        // Display Linked List
        displayList();

    }

}