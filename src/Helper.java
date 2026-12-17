public class Helper {
    public static int numeroCaracteres(String palabra) {
        return(palabra.length());
    }

    public static int numeroVocales(String palabra) {
        int numVocales = 0;
        for (char letra : palabra.toLowerCase().toCharArray()) {
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u')
                numVocales++;
        }
        return(numVocales);
    }

    public static int numeroConsonantes(String palabra) {
        int numConsonantes = 0;
        for (char letra : palabra.toLowerCase().toCharArray()) {
            if (letra != 'e' && letra != 'i' && letra != 'o' && letra != 'u' && letra > 97 && letra < 123)
                numConsonantes++;
            else if(letra == 'ñ')
                numConsonantes++;
        }
        return(numConsonantes);
    }

    public static int numeroPalabras(String palabra) {
        int palabras = 1;
        char[] palabrasArray = palabra.trim().toCharArray();
        for (int i = 0; i < palabrasArray.length; i++) {
            if (palabrasArray[i] == ' ' && palabrasArray[i + 1] != ' ')
                palabras++;
        }
        return(palabras);
    }

      public static boolean contienePalabra(String palabra, String palabraBuscada) {
        if (palabraBuscada == "")
            return(false);
        return(palabra.toLowerCase().contains(palabraBuscada.toLowerCase()));
      }

    public static boolean esPrimeraLetraVocal(String palabra) {
        char primeraLetra = palabra.trim().charAt(0);
        return(primeraLetra == 'a' || primeraLetra == 'e' || primeraLetra == 'i' || primeraLetra == 'o' || primeraLetra == 'u');
    }
}
