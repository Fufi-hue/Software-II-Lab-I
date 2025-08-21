abstract class VehiculoElectrico extends Vehiculo {
    protected  int capacidadBateria;
    protected int autonomia;

    public VehiculoElectrico(String marca, String modelo, int año, double precio, int capacidadBateria, int autonomia) {
        super(marca, modelo, año, precio);
        this.capacidadBateria = capacidadBateria;
        this.autonomia = autonomia;
    }

    public void cargarBateria() {
        System.out.println("Cargando la batería del vehículo eléctrico " + marca + " " + modelo + ".");
    }

    public abstract void modoEcoActivar();

       
    public abstract double calcularEficiencia();


}