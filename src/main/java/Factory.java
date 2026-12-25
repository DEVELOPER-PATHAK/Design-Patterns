import java.util.Objects;

interface Logistics{
    void send();
}

class Air implements Logistics{
    @Override
    public void send() {
        System.out.println("Send via Air");
    }
}
class Road implements Logistics{
    @Override
    public void send() {
        System.out.println("Send via Road");
    }
}
class LogisticFactory{
    public static Logistics getInstance(String mode){
        if(Objects.equals(mode, "air")) return new Air();
        else return new Road();
    }
}

class LogisticService {
    public static  void send(String mode) {
        Logistics l1 = LogisticFactory.getInstance(mode);
        l1.send();
    }
}

public class Factory {
    public static void main(String[] args ){
         LogisticService.send("air");
         LogisticService.send("road");
    }
}

