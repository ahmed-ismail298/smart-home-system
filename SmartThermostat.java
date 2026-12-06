public class SmartThermostat extends Device {
    
    double currentTemp;
    double targetTemp;
    
    SmartThermostat(String name, boolean isOn, double currentTemp, double targetTemp){
        super(name, isOn);
        this.currentTemp = currentTemp;
        this.targetTemp = targetTemp;
    }

    SmartThermostat(String name, double currentTemp, double targetTemp){
        super(name);
        this.currentTemp = currentTemp;
        this.targetTemp = targetTemp;
    }

    void status(){
        if(this.currentTemp > this.targetTemp){
            System.out.println("Cooling...");
        } else if(this.currentTemp < this.targetTemp){
            System.out.println("Heating...");
        } else {
            System.out.println("Idle");
        }
    }

    void adjustTarget(double targetTemp){
        this.targetTemp = targetTemp;
    }
}
