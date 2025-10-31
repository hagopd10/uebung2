package h2;

public class H2_main {
public static void main(String[] args) {
	int i=6,j=162,k=546,min=1,max=5999;//Wert kann beliebig veröndert werden
	
	min = Math.min(k, Math.min(i, j)); // Minimum aus i, j, k bestimmen
	
	
	max = Math.max(k, Math.max(i, j)); // Maximum aus i, j, k bestimmen
	
	System.out.println("min = " + min );
	System.out.println("max = " + max );
	
	
}
}
