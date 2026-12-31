import java.util.ArrayList;
import java.util.List;

interface Subscriber {
    void update(String videoTitle);
}
class EmailSubscriber implements Subscriber {
    private String email;

    public EmailSubscriber(String email){
        this.email=email;
    }

    @Override
    public void update(String videoTitle){
        System.out.println("Email sent to " + email + "for video=" + videoTitle);
    }
}

class MobileSubscriber implements Subscriber {
    private String name;

    public MobileSubscriber(String name){
        this.name= name;
    }

    @Override
    public void update(String videoTitle){
        System.out.println("Notification sent to " + name + "for video=" + videoTitle);
    }

}

interface Channel {
    void addSubscriber(Subscriber subscriber);
    void removeSubscriber(Subscriber subscriber);
    void uploadVideo(String videoTitle);
}

class YTChannel implements Channel {
    private String channelname;
    private List<Subscriber> subscribers= new ArrayList<>();

    public YTChannel(String channelname){
        this.channelname= channelname;
    }

    @Override
    public void addSubscriber(Subscriber subscriber){
        subscribers.add(subscriber);
    }
    @Override
    public void removeSubscriber(Subscriber subscriber){
        subscribers.remove(subscriber);
    }

    public void notify(String videoTitle){
        for(Subscriber subscriber : subscribers){
            subscriber.update(videoTitle);
        }
    }

    @Override
    public void uploadVideo(String videoTitle){
        notify(videoTitle);
    }

}
public class Observer {
    public static void main(String[] args){
        Channel ch= new YTChannel("DPInsights");
        ch.addSubscriber(new EmailSubscriber("dp@123.com"));
        ch.addSubscriber(new MobileSubscriber("XYZ"));
        Subscriber s= new MobileSubscriber("ABC");
        ch.addSubscriber(s);

        ch.uploadVideo("Let's make 2027 great");

        ch.removeSubscriber(s);

        ch.uploadVideo("We will do for sure");
    }
}
