public class SmartLight extends Device {

    int level;
    int previos;

    SmartLight(String name, boolean isOn, int level){
        super(name, isOn);
        this.level = level;
    }

    SmartLight(String name, int level){
        super(name);
        this.level = level;
    }

    SmartLight(String name, boolean isOn){
        super(name, isOn);
        this.level = 50;
    }

    SmartLight(String name){
        super(name);
        this.level = 0;
    }

    void turnOn(int level){
        this.level = level;
        isOn = true;
        System.out.println("Turned on, brightness set to " + this.level);
    }
    
    @Override 
    void turnOn(){
        if  (previos != 0){
            this.level = previos;
        } else if (this.level == 0){
            this.level = 50;
        }
        isOn = true;
        System.out.println("Turned on, brightness defaulted at " + this.level);
    }

    @Override 
    void turnOff(){
        previos = this.level;
        this.level = 0;
        isOn = false;
        System.out.println("Turned off");
    }
    
}
