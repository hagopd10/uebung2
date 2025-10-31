package h3;

public class H3_main {
public static void main(String[] args) {
	
int i=10,j=704,k=-10;

boolean nr1 = i > j; // Ausdruck 1: i ist größer als j
boolean nr2 = i > 20; // Ausdruck 2: i ist größer als 200
boolean nr3 = j > 100; // Ausdruck 3: j ist größer als 100



	if (nr1 && !nr2 && !nr3) {
		// 1.Fall: Ausdruck nr1 wahr und Ausdruck nr2 und Ausdruck nr3 sind nicht wahr
		k = 1;
		
	
		} else if (nr1 && nr2 && !nr3) {
			// 2.Fall:  Ausdruck nr1 und Ausdruck nr2 wahr und ist Ausdruck nr3 nicht wahr
			k = 2;
			
		} else if (nr1 && nr2 && nr3) {
			// 3.Fall: Ausdruck nr1 und Ausdruck nr2 und Ausdruck nr3 wahr
				k = 3;
			
		} else if (!nr1 && !nr2 && !nr3) {
			// 4.Fall: Alle drei Ausdrücke sind nicht wahr
				k = 4;
				
		} else {
			// In allen anderen Fällen
			k = -10; 
			}
		
			System.out.println("k=" + k);

		}
}		
