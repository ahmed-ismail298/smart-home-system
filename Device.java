public abstract class Device {

    static int deviceCounter;
    int id;
    String name;
    boolean isOn;
    
    Device(String name, boolean isOn){
        this.name = name;
        this.isOn = isOn;
        this.id += (deviceCounter + 1);
        deviceCounter++;
    }

    Device(String name){
        this.name = name;
        this.isOn = false;
        this.id += (deviceCounter + 1);
        deviceCounter++;
    }

    void turnOn(){
        this.isOn = true;
    }

    void turnOff(){
        this.isOn = false;
    }

    static void shutdown(Device[] device){
        for(int i = 0; i < device.length; i++){
            device[i].turnOff();
            System.out.println(device[i].name + "'s id: " +device[i].id);
            System.out.println("Its current status: " + (device[i].isOn ? "ON" : "OFF"));
        }
        System.out.println("Total number of devices: " + deviceCounter);
    }

}
