public class Main {
    public static void main(String[] args) {

        // Crear objetos
        Moto moto = new Moto("Suzuki", 180, false);
        Bus bus = new Bus("Transmilenio", 120, 40);

        // Usar métodos
        moto.conducir();
        moto.aumentarVelocidad();

        System.out.println();

        bus.conducir();
        bus.aumentarVelocidad();
    }
}
