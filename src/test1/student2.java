package test1;
import java.util.Scanner;

public class student2 {
	String name;
	int tamil,english,math,science,social;
	int total,average;
	
	
	//constructor
	student2(String name,int tamil,int english,int math,int science,int social) {
		this.name=name;
		this.tamil=tamil;
		this.english=english;
		this.math=math;
		this.science=science;
		this.social=social;
		
	}
	
	//method functions
	void display() {
		System.out.println("name:" +name);
		System.out.println("tamil:" +tamil);
		System.out.println("english:" +english);
		System.out.println("math:" +math);
		System.out.println("science:" +science);
		System.out.println("social:" +social);
		System.out.println("average:" +average);
	}
	void cal() {
		total=tamil+english+math+science+social;
		System.out.println("Total:"+total);
	}
	
	void Mark() {
		average=total/5;
		System.out.println("Average:"+average);
	}
	
	
public static void main(String []args) {
Scanner sc=new Scanner(System.in);

System.out.print("Enter the name:");
String name=sc.nextLine();

System.out.print("Enter tamil mark:");
int tamil=sc.nextInt();

System.out.print("Enter english mark:");
int english=sc.nextInt();

System.out.print("Enter math mark:");
int math=sc.nextInt();

System.out.print("Enter science mark:");
int science=sc.nextInt();

System.out.print("Enter social mark:");
int social=sc.nextInt();


student2 obb=new student2(name, tamil, english, math, science, social); //pass constructor
obb.cal();   //call method
obb.Mark();
obb.display();

//Ternary Operator
String ternary=(obb.average>=40)?"pass":"fail";
System.out.println(ternary);

int result=obb.average/10;
System.out.println("CGPA:"+result);


//Switch functions
switch(result) {
case 10:
	System.out.println("Topper");
	break;
case 9: 
	System.out.println("Grade A");
	break;

case 8: 
	System.out.println("Grade B");
	break;
	
case 7: 
	System.out.println("Grade C");
	break;
	
case 6: 
	System.out.println("Grade D");
	break;
	
default :
	System.out.println("worst Student");
	break;
}
sc.close();
}
}
