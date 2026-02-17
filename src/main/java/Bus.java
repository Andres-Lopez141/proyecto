public class Bus extends Vehiculo {
    private int capacidadPasajeros;

    public Bus(String marca, int velocidadMaxima, int capacidadPasajeros) {
        super(marca, velocidadMaxima);
        this.capacidadPasajeros = capacidadPasajeros;
    }

    @Override
    public void conducir() {
        System.out.println("El bus de marca " + marca +
                " lleva a " + capacidadPasajeros + " personas.");
    }
}

