import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ESCRIBE TU NOMBRE: ");
        String nombre = sc.nextLine();
        System.out.println("ESCRIBE TU CARRERA: ");
        String carrera = sc.nextLine();

        System.out.println("ESCRIBE CALIFICACION 1");
        int cal1 = sc.nextInt();
        System.out.println("ESCRIBE CALIFICACION 2");
        int cal2 = sc.nextInt();
        System.out.println("ESCRIBE CALIFICACION 3");
        int cal3 = sc.nextInt();

        int prom = (cal1 + cal2 + cal3)/3;
        String estado, letra = "";
        if(prom >= 7){
            estado = "APROBADO";
        }else{
            estado = "REPROBADO";
        }

        if(prom == 10){
            letra = "E";
        }
        else if(prom == 9) {
            letra = "A";
        }
        else if(prom == 8) {
            letra = "B";
        }
        else if(prom == 7) {
            letra = "R";
        }

        System.out.println("****************************\nNOMBRE: "+nombre+"\nCARRERA: "+carrera+"\nESTADO: "+estado+"\nINSIGNIA: "+letra);


    }
}