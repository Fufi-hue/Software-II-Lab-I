public class Motocicleta extends Vehiculo {
    private final boolean tieneSidecar;
    private final int cilindrada;

    public Motocicleta(String marca, String modelo, int año, double precio, boolean tieneSidecar, int cilindrada) {
        super(marca, modelo, año, precio);
        this.tieneSidecar = tieneSidecar;
        this.cilindrada = cilindrada;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tiene Sidecar: " + (tieneSidecar ? "Sí" : "No"));
        System.out.println("Cilindrada: " + cilindrada + " cc");
    }

    public void hacerCaballito() {
        System.out.println("La motocicleta " + marca + " " + modelo + " está haciendo un caballito.");
    }

}