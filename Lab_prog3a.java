abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated; 

    EnergySource(int sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("ID: " + sourceId + " | Source: " + sourceName + 
                           " | Generated: " + energyGenerated + " kWh" + 
                           " | Efficiency: " + calculateEfficiency() + "%");
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 5000.0) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 8000.0) * 100;
    }
}

public class EnergyDemo {
    public static void main(String[] args) {
        EnergySource ref;

        ref = new SolarEnergy(1, "Solar Plant A", 4000);
        ref.display();
        ref = new WindEnergy(2, "Wind Farm B", 6000);
        ref.display(); 
    }
}
