/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main
{
	static int calculatePerimeter(int length , int breadth) {
	    return 2 * (length + breadth);
	    
	}
	public static void main(String[] args) {
	    int length=10;
	    int breadth=20;
	    int perimeter = calculatePerimeter(length,breadth);
	    System.out.println("The perimeter of rectangle is :" + perimeter);
	}
}
