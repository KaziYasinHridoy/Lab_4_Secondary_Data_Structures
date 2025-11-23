import javax.swing.*;

/*You will have to complete the FruitNode Contrustor first
 then within this class you only have to complete two methods
 hashFunction() and insert()
 the rest of the metods are already written
 DO NOT TOUCH any other methods or codes*/
public class HashTable {

    //ht[] :: is the HashTable array that stores the FruitNode objects
    private FruitNode[] ht;

    //Constructor that initializes the HashTable array
	//DO NOT change this Constructor
    public HashTable(int size){
        this.ht = new FruitNode[size];
    }
    //This method basically prints the HashTable
    //DO NOT change this method
    public void show(){
        for(int i=0; i<ht.length; i++){
            System.out.print( i+" " );
            FruitNode n = ht[i];
            while (n!=null){
                System.out.print("('"+n.fruit[0]+"', "+n.fruit[1]+") --> ");
                n = n.next;
            }
            System.out.println();
        }
    }

    //you need to COMPLETE this method
    public int hashFunction( String key ){
        // TO DO
        if (key==null) return -1;
        int sum=0;
        if(key.length()%2==0) {
            for (int i = 0; i <key.length() ; i+=2)
                sum+=(int)key.charAt(i);
            return sum%key.length();
        }
        for (int i = 1; i <key.length() ; i+=2)
            sum+=(int)key.charAt(i);
        return sum% ht.length;
    }

    //you need to COMPLETE this method
    //The insert() method will create a FruitNode using name(Key) & price(value)
	//then inserts it in the proper hashed index
    //If collision occurs resolve using the steps explained in the question
    public void insert(String key, Integer value){
        // TO DO
        int index=hashFunction(key);
        if (index==-1||key==null)return;
        FruitNode newnode= new FruitNode(key, value);
        if (ht[index]==null) {
            ht[index]=newnode;
        }
        else {
            FruitNode pre=null,cur=ht[index];
            while (cur!=null&&(int)cur.fruit[1]>(int)newnode.fruit[1]){
                pre=cur;
                cur=cur.next;
            }
            if (pre==null) {
                newnode.next=cur;
                cur=newnode;
            }
            else {
                pre.next=newnode;
                newnode.next=cur;
            }
        }
    }
}
