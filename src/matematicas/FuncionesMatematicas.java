package matematicas;
/*
            1. esCapicua: Devuelve verdadero si el número que se pasa como parámetro es capicúa y falso en caso
            contrario.
            2. esPrimo: Devuelve verdadero si el número que se pasa como parámetro es primo y falso en caso
            contrario.
            3. siguientePrimo: Devuelve el menor primo que es mayor al número que se pasa como parámetro.
            4. potencia: Dada una base y un exponente devuelve la potencia.
            5. digitos: Cuenta el número de dígitos de un número entero.
            6. voltea: Le da la vuelta a un número.
            7. digitoN: Devuelve el dígito que está en la posición n de un número entero. Se empieza contando
            por el 0 y de izquierda a derecha.
            8. posicionDeDigito: Da la posición de la primera ocurrencia de un dígito dentro de un número
            entero. Si no se encuentra, devuelve -1.
            9. quitaPorDetras: Le quita a un número n dígitos por detrás (por la derecha).
            10. quitaPorDelante: Le quita a un número n dígitos por delante (por la izquierda).
            11. pegaPorDetras: Añade un dígito a un número por detrás.
            12. pegaPorDelante: Añade un dígito a un número por delante.
            13. trozoDeNumero: Toma como parámetros las posiciones inicial y final dentro de un número y
            devuelve el trozo correspondiente.
            14. juntaNumeros: Pega dos números para formar uno.
        */
public interface FuncionesMatematicas {
    
    // ─────────────────────────────────────────────
    //  FUNCIONES COMPLEJAS (dependen de muchas otras)
    // ─────────────────────────────────────────────

    /**
     * 
     * @param numero
     * @return
     */
    public static boolean esCapicua(int numero){
        return esCapicua((long)numero);
    }

    /**
     * 
     * @param numero
     * @return
     */
    public static boolean esCapicua(long numero){
        return numero == voltea(numero);
    }

    /**
     * 
     * @param numero
     * @return
     */
    public static int voltea(int numero){
        return (int) voltea((long) numero);
    }

    /**
     * 
     * @param numero
     * @return
     */
    public static long voltea(long numero){
        boolean negativo = numero < 0;
        numero = Math.abs(numero);
        int volteado = 0;
        for(int i=1; i<=digitos(numero);i++)
            volteado = pegaPorDetras(volteado, digitoN(numero, digitos(numero)-i));
        return (negativo)?-volteado:volteado;
    }

    public static int digitoN(int numero, int posicion){
        return (int) trozoDeNumero(numero, posicion, posicion);
    }

    public static int digitoN(long numero, int posicion){
        return (int) trozoDeNumero(numero, posicion, posicion);
    }

    public static int posicionDeDigito(int numero, int digito){
        return posicionDeDigito((long)numero, digito);
    }

    public static int posicionDeDigito(long numero, int digito){
        for(int i=0; i<digitos(numero);i++){
            if(digitoN(numero, i)==digito)
                return i;
        }
        return -1;
    }

    public static int pegaPorDelante(int numero, int digito){
        return (int) pegaPorDelante((long) numero, digito);
    }

    public static long pegaPorDelante(long numero, int digito){
        return juntaNumeros(digito, numero);
    }     

    public static int juntaNumeros(int numero1, int numero2){
        return (int) juntaNumeros((long) numero1, (long) numero2);
    }

    public static long juntaNumeros(long numero1, long numero2){
        int digitosSegundo = digitos(numero2);
        for(int i=0;i<digitosSegundo;i++){            
            numero1 = pegaPorDetras(numero1, digitoN(numero2, i));            
        }
        return numero1;
    }

    public static int quitaPorDetras(int numero, int digitos){
        return (int) quitaPorDetras((long)numero, digitos);
    }

    public static int quitaPorDelante(int numero, int digitos){
        return (int) quitaPorDelante((long)numero, digitos);
    }

    public static long trozoDeNumero(long numero, int inicio, int fin){
        if(inicio <= fin){            
            numero = quitaPorDetras(numero, digitos(numero)-fin-1);
            return quitaPorDelante(numero, inicio);
        }
        return numero;
    }

    public static int trozoDeNumero(int numero, int inicio, int fin){                
        return (int) trozoDeNumero((long)numero, inicio, fin);
    }

    // ─────────────────────────────────────────────
    //  PRIMOS (usan funciones de nivel medio)
    // ─────────────────────────────────────────────

    public static boolean esPrimo(int numero){
        return esPrimo((long)numero);
    }

    public static short siguientePrimo(short numero){
        return (short) siguientePrimo((long)numero);
    }

    public static int siguientePrimo(int numero){
        return (int) siguientePrimo((long)numero);
    }

    public static long siguientePrimo(long numero){
        while(!esPrimo(++numero)){}
        return numero;
    }

    public static boolean esPrimo(long numero){
        for(int i = 2; i<=numero/2; i++){
            if(numero % i == 0)
                return false;
        }
        return true;
    }

    // ─────────────────────────────────────────────
    //  POTENCIAS (nivel medio)
    // ─────────────────────────────────────────────

    public static float potencia(float base, int exponente){
        return (float) potencia((double)base, exponente);
    }

    public static double potencia(double base, int exponente){        
        return (exponente<0)?(double)1/_potencia(base, Math.abs(exponente)):_potencia(base, exponente);
    }

    private static double _potencia(double base, int exponente){
        double res = 1;
        for(int i=0;i<exponente;i++){
            res*=base;
        }
        return res;
    }

    // ─────────────────────────────────────────────
    //  DIGITOS (nivel medio)
    // ─────────────────────────────────────────────

    public static int digitos(int numero){
        return digitos((long)numero);
    }

    public static int digitos(long numero){
        numero = Math.abs(numero);
        int digitos = 0;
        do{
            digitos++;
            numero/=10;
        }
        while(numero>0);
        return digitos;            
    }

    // ─────────────────────────────────────────────
    //  PEGAR Y QUITAR DÍGITOS (nivel básico)
    // ─────────────────────────────────────────────

    public static int pegaPorDetras(int numero, int digito){
        return (int) pegaPorDetras((long)numero, digito);
    }

    public static long pegaPorDetras(long numero, int digito){
        return numero*10+digito;
    }

    public static long quitaPorDetras(long numero, int digitos){
        return numero/(long)potencia(10,digitos);
    }

    public static long quitaPorDelante(long numero, int digitos){
        return numero % (int)potencia(10, digitos(numero)-digitos);
    }

    
}
