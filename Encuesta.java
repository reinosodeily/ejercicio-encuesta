import java.util.Scanner;

public class Encuesta {

    public static void main(String[] args) {
        Scanner leer = new Scanner (System.in);
        double excelente = 0, bueno = 0, regular = 0, malo = 0, terminarEcuesta = 0;
        int opcion;
        boolean encuestas = true;
        
        do{
            System.out.println(" cual es su nivel de satisfaccion con el servicio prestado del");
            System.out.println("eliga ua opcion del 1 al 5");
            System.out.println(" 1.malo");
            System.out.println("2.regular");
            System.out.println("3.bueno");
            System.out.println("4.excelente");
            System.out.println("terminar encuesta");
            opcion = leer.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println( "has elegido que el servicio es malo");
                    malo++;
                    break;
            case 2:
                    System.out.println( "has elegido que el servicio es regular");
                    regular++;
                    break;
            case 3:
                    System.out.println( "has elegido que el servicio es bueno");
                    bueno++;
                    break;
            case 4:
                    System.out.println( "has elegido que el servicio es exelete");
                    excelente++;
                    break;
           case 5:
                    System.out.println( "terminar encuesta");
                    encuestas = false;
                    terminarEcuesta++;
                    break;

                default:
                    sy
                    break;
            }


        } while (encuestas);
    }
}