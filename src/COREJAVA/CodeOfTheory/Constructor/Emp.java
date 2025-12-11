package COREJAVA.CodeOfTheory.Constructor;

public class Emp
{
	String name ; 
	int sal ;
	int eid  ;
	int comm ;
	
	Emp(int e  , String n , int s , int c )
	{
		 this.name = n ;
		 this.sal = s ;
		 this.eid = e ;
		 this.comm = c ;
	}
	
	public static void main(String[] args) {
		Emp e1 = new Emp(101 , "Dhiraj" ,400 , 200);
		
		System.out.println(e1.name);
		System.out.println(e1.sal);
		System.out.println(e1.comm);
		System.out.println(e1.eid);
		
	}

}