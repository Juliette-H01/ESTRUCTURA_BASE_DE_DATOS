public class CalculadoraIMC {
    public static void main(String[] args) {
        double peso = 70.0;
        double estatura = 1.75;
    
    double IMC = peso / (estatura * estatura);

    System.out.println("===CALCULADORA DE IMC===");
    System.out.println("Peso: "+peso + "kg");
    System.out.println("Estatura: "+ estatura + "m");
    System.out.println("Tu IMC calculado es: "+ IMC);

    }
}
