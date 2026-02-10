package ThreadCreation;

class ParkingSlot{
    private String vehicle;
    private boolean occupied = false;

    public synchronized void park(String vehicle) throws InterruptedException{
        while(occupied){
            wait();
        }
        this.vehicle = vehicle;
        occupied = true;
        System.out.println("Vehicle has parked: " + vehicle);
        notify();
    }

    public synchronized void unpark() throws InterruptedException{
        while(!occupied){
            wait();
        }
        occupied = false;
        System.out.println("Vehicle has left: " + vehicle);
        notify();
    }
}

class VehicleEntry extends Thread{
    ParkingSlot slot = new ParkingSlot();

    public VehicleEntry(ParkingSlot slot){
        this.slot = slot;
    }

    @Override
    public void run(){
        try{
            for(int i = 0; i < 5; i++){
                slot.park("Car");
                Thread.sleep(1000);
            }
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}

class VehicleExit extends Thread{
    ParkingSlot slot = new ParkingSlot();

    public VehicleExit(ParkingSlot slot){
        this.slot = slot;
    }

    @Override
    public void run(){
        try{
            for(int i = 0; i < 5; i++){
                slot.unpark();
                Thread.sleep(1000);
            }
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}





public class VehicleProducerConsumer {
    public static void main(String[] args) {
        ParkingSlot slot = new ParkingSlot();

        new VehicleEntry(slot).start();
        new VehicleExit(slot).start();

    }
}