import java.util.Scanner;

public class Vehiculo {
    protected String marca;
    protected int velocidadMaxima;
    protected int velocidadActual;

    public Vehiculo(String marca, int velocidadMaxima) {
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
        this.velocidadActual = 0;
    }

    public void conducir() {
        System.out.println("El vehículo de marca " + marca + " está avanzando.");
    }

    public void aumentarVelocidad() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la velocidad a aumentar: ");
        int aumento = sc.nextInt();

        if (velocidadActual + aumento <= velocidadMaxima) {
            velocidadActual += aumento;
            System.out.println("Velocidad actual: " + velocidadActual + " km/h");
        } else {
            velocidadActual = velocidadMaxima;
            System.out.println("Se alcanzó la velocidad máxima: " + velocidadMaxima + " km/h");
        }
    }
}
