package conversoesentretipos;

public class ConversoesEntreTipos {

    public static void main (String[] args) {

        int numeroInt = 3;
        double numeroDouble = numeroInt;

        System.out.println(numeroDouble);
        System.out.println(numeroInt);

        int outroNumeroInt = (int) numeroDouble;
        System.out.println(outroNumeroInt);

        int terceiroNumeroInt = (int) 5.76;
        System.out.println(terceiroNumeroInt);

        String tipoString = String.valueOf(10);
        System.out.println(tipoString);

        int tipoInt = Integer.parseInt(tipoString);
        System.out.println(tipoInt);
    }
}
