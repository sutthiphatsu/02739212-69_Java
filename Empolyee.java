import java.util.Scanner;

public class Empolyee{
        private String name;
        private int id;
        private String quailfiction;
public Empolyee(String Name, int Id, String Quailfiction) {
    name = Name;
    id = Id;
    quailfiction = Quailfiction;
    }
public void setName(String n){
    name = n;
}
public String getName(){
    return name;
}
public void setId(int i){
    id = i;
}
public int getid(){
    return id;
}
public void setquailfiction(String q){
    quailfiction = q;
}
public String getquailfiction(){
    return quailfiction;
}
public void Displayinfo(){
    System.out.printf("Welcome my Empolyee\n%s!\n",getName(),getid(),getquailfiction());
}
public  void getdata(){
    Scanner getdata = new Scanner(System.in); 
    System.out.println("Enter Name: ");
    setName(getdata.nextLine());
    System.out.println("Enter id: ");
    setId(getdata.nextInt());
    System.out.println("Enter quailfiction: ");
    setquailfiction(getdata.nextLine());
}
}