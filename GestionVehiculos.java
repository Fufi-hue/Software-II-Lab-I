
import java.util.ArrayList;
import java.util.List;

public class GestionVehiculos{
    
    public void main(String[] args) {
        System.out.println("Gestión de Vehículos iniciada.");

        // TODO: Crear una lista en la que agregues distintos vehiculos y luego itera sobre cada uno para llamar al método común mostrarInfo() y encender
       System.out.println("Gestión de Vehículos iniciada.");

 
        List<Vehiculo> vehiculos = new ArrayList<>();
        

        vehiculos.add(new Tesla("Tesla", "Model S", 2022, 79999.99, 100, 600, true));
        vehiculos.add(new Motocicleta("Yamaha", "MT-07", 2021, 7500.00, true, 300));
        vehiculos.add(new Auto("Toyota", "Corolla", 2020, 20000.00, 4, "Gasolina"));

    
        for (Vehiculo vehiculo : vehiculos) {
            System.out.println("\n=== Información del Vehículo ===");
            vehiculo.mostrarInfo();
            vehiculo.encender();
        }
        
        Tesla miTesla = new Tesla("Tesla", "Model S", 2022, 79999.99, 100, 600, true);
        miTesla.mostrarInfo();
        miTesla.cargarBateria();
        miTesla.modoEcoActivar();   
        miTesla.activarAutopilot();


        Motocicleta miMoto = new Motocicleta("Yamaha", "MT-07", 2021, 7500.00, true, 300);
        miMoto.mostrarInfo();
        miMoto.hacerCaballito();

        Auto auto = new Auto("Toyota", "Corolla", 2020, 20000.00, 4, "Gasolina");
        auto.mostrarInfo();
        auto.activarAireAcondicionado();
       
    }
}