public class SmartHome {

    public static void main(String[] args){

        SmartLight b1 = new SmartLight("bulb1", true, 70);
        SmartLight b2 = new SmartLight("bulb2", true);

        SmartThermostat t1 = new SmartThermostat("temp1", true, 30, 23);
        SmartThermostat t2 = new SmartThermostat("temp2", true, 18, 32);

        Device[] RoomHub = {b1, b2, t1, t2};
        Device.shutdown(RoomHub);

        b1.turnOn();
        System.out.println(b1.level);
    }
    
}
