import java.util.Scanner;

public class uni3Exe11 {
    private float temperaturaCelsius;

    public uni3Exe11(float temperaturaCelsius) {
        this.temperaturaCelsius = temperaturaCelsius;
    }

    public float converterCelsiusParaFahrenheit() {
        return (temperaturaCelsius * 9 / 5) + 32;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira a temperatura em Celsius: ");
        float temperaturaCelsius = sc.nextFloat();
        uni3Exe11 conversor = new uni3Exe11(temperaturaCelsius);
        System.out.printf("A temperatura em Fahrenheit é: %.2f\n", conversor.converterCelsiusParaFahrenheit());
        sc.close();
    }
}
