public class Tesla extends VehiculoElectrico {
    private final boolean autopilot;

    public Tesla(String marca, String modelo, int año, double precio, int capacidadBateria, int autonomia, boolean autopilot) {
        super(marca, modelo, año, precio, capacidadBateria, autonomia);
        this.autopilot = autopilot;
    }


    @Override
    public void modoEcoActivar() {
        System.out.println("Modo Eco activado en el vehículo eléctrico " + marca + " " + modelo + ".");
    }

    @Override
    public double calcularEficiencia() {
        return (double) autonomia / capacidadBateria;
    }

    public void activarAutopilot() {
        if (autopilot) {
            System.out.println("Autopilot activado en el Tesla " + marca + " " + modelo + ".");
        } else {
            System.out.println("Este Tesla no tiene Autopilot.");
        }
    }

}