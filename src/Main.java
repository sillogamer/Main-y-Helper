import java.util.Scanner;

public class Main {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Escribe lo que quieras: ");
        String palabra = scanner.nextLine();
        System.out.printf("La palabra tiene %d caracteres.%n", Helper.numeroCaracteres(palabra));
        System.out.printf("La palabra tiene %d vocales.%n", Helper.numeroVocales(palabra));
        System.out.printf("La palabra tiene %d consonantes.%n", Helper.numeroConsonantes(palabra));
        System.out.printf("La palabra tiene %d palabras.%n", Helper.numeroPalabras(palabra));
        System.out.print("Escribe una palabra para que sea buscada: ");
        String palabraBuscada = scanner.nextLine();
        if (Helper.contienePalabra(palabra, palabraBuscada))
            System.out.printf("- Sí que contiene la palabra %s.%n", palabraBuscada);
        else
            System.out.printf("- No contiene la palabra \"%s\".%n", palabraBuscada);
        if (Helper.esPrimeraLetraVocal(palabra))
            System.out.println("La primera letra SÍ es vocal.");
        else
            System.out.println("La primera letra NO es vocal.");
        
    }
}
