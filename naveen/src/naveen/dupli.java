package naveen;


public class dupli { 
static int a;
public void run () {
	System.out.println("running");
}
public dupli() {
System.out.println("walking");}
public dupli(int a) {
	System.out.println(a+45);
}
public static void main(String[]args) {
	dupli d=new dupli();
	dupli d1=new dupli(6);
	d.run();
	
}

}
