package src;
import java.util.*;
public class Student {
	static int n;
	static String name[];
	static int marks[];
	public static void add()
	{
		System.out.print("Enter the number of Students: ");
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		name=new String[n];
		marks=new int[n];
		for(int i=0;i<n;i++)
		{
			System.out.println("Enter the details of Student "+(i+1)+":");
			System.out.print("Enter Name: ");
			name[i]=sc.next();
			System.out.print("Enter the marks: ");
			marks[i]=sc.nextInt();
		}
	}
	public static void display()
	{
		System.out.println("Student Details: ");
		for(int i=0;i<n;i++)
		{
			System.out.print("\nName: "+name[i]);
			System.out.print("\n");
			System.out.print("Marks: "+marks[i]);
		}
	}
	public static void search()
	{
		String search;
		int f=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("\nEnter the name of Student to be searched");
		search=sc.next();
		for(int i=0;i<n;i++)
		{
			if(search.equals(name[i]))
				f=1;
		}
		if(f==1)
			System.out.println("Found");
		else
			System.out.println("Not Found");
	}
	public  static void avg()
	{
		int avg=0,sum=0;
		for(int i=0;i<n;i++)
		{
			sum=sum+marks[i];
		}
		avg=sum/n;
		System.out.println("Average Marks: "+avg);
	}
	public static void topper()
	{
		int top=marks[0];
		String topper="";
		for(int i=0;i<n;i++)
		{
			if(top<marks[i])
			{
				top=marks[i];
				topper=name[i];
			}	
		}
		System.out.println("Top Scorer: "+topper+" with marks: "+top);
	}

	public static void main(String[] args) {
		int choice;
		Scanner sc=new Scanner(System.in);
		while(true)
		{
			System.out.println("\n--------STUDENT MANAGEMENT--------");
			System.out.println("\n1.Add Student");
			System.out.println("\n2.View Students");
			System.out.println("\n3.Search Student");
			System.out.println("\n4.Average Marks");
			System.out.println("\n5.Topper");
			System.out.println("\n6.Exit");
			System.out.println("\nEnter the choice: ");
			choice=sc.nextInt();
			switch(choice)
			{
			case 1:add();
			break;
			case 2:display();
			break;
			case 3:search();
			break;
			case 4:avg();
			break;
			case 5:topper();
			break;
			case 6:System.exit(0);
			default:
				System.out.println("Invalid Choice");
			
			}
		}
	}

}
