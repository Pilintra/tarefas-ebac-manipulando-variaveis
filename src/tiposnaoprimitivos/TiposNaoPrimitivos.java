package tiposnaoprimitivos;

public class TiposNaoPrimitivos {
    public static void main (String[] args)
    {
        // Tipos primitivos: int, double, float, char, boolean...

        int meuPrimeiroNumero = 10;
        int meuSegundoNumero = meuPrimeiroNumero;

        System.out.println(meuPrimeiroNumero);
        System.out.println(meuSegundoNumero);

        meuSegundoNumero = 20;

        System.out.println(meuSegundoNumero);

        // Tipos não primitivos: String, Integer(Wrapper int), Double(Wrapper double), Float, Character(Wrapper char), Boolean...

        Integer primeiroNumero = 30;

        System.out.println(primeiroNumero);
        System.out.println(primeiroNumero.compareTo(30));
        System.out.println(primeiroNumero.doubleValue());
    }
}
