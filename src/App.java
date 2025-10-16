import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        String palabra = "bienvenido";
        char[] descubiertas = new char[palabra.length()];
        int sumaintentos = 0;
        int intentostotales = 10;
        boolean palabraAdivinada = false;
        
        for( int i = 0; i<palabra.length();i++){
            descubiertas[i] = '_';
        }

        System.out.println("La palabra a encontrar tiene : " + palabra.length() + " letras");

        while(!palabraAdivinada && sumaintentos < intentostotales ){
            System.out.println("Introduce una letra, por favor");
            
            char letra = Character.toLowerCase(scanner.next().charAt(0));
            
            boolean letraCorrecta = false;

            for(int i=0;  i<palabra.length(); i++){
                if(palabra.charAt(i) == letra){
                    descubiertas[i] = letra;
                    letraCorrecta = true;
                }
            }

            if(!letraCorrecta){
                sumaintentos++;
                System.out.println("!Letra incorrecta cuentas con " + (intentostotales - sumaintentos) + "intentos");
            }

            if(String.valueOf(descubiertas).equals(palabra)){
                palabraAdivinada = true;
                System.out.println("Felcicidades, has adivinado la palabra secreta: " + String.valueOf(descubiertas));
                break;
            }

            System.out.print("Palabra a adivinar:  ");
            System.out.println(descubiertas);
        }


        scanner.close();
    }
}
