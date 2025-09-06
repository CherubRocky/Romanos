import java.util.Scanner;
public class PruebaRomanos {
    public static void main(String[] args) {
	Scanner teclitas = new Scanner(System.in);
	System.out.println("Introduzca un número romano.");
	String romanu = teclitas.nextLine();
	System.out.println("Introduzca otro número romano.");
	String romand = teclitas.nextLine();
	Romanos r = new Romanos();
	r.opera(romanu, romand);
    }

}
