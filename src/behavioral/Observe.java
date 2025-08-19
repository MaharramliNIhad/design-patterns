package behavioral;

import java.util.ArrayList;
import java.util.List;

public interface Observe {
    void update(String message);
}
class Follower implements Observe {
private String name;
Follower(String name) {
    this.name = name;
}
    @Override
    public void update(String message) {
        System.out.println(this.name + " recived " + message);
    }
}
class Channel{
    List<Observe> followers=new ArrayList<>();
    public void add(Observe observe){
        followers.add(observe);
    }
    public void notify(String message){
        for(Observe observe:followers){
            observe.update(message);
        }
    }

    public static void main(String[] args) {
        Channel channel=new Channel();
        channel.add(new Follower("Nihad"));
        channel.add(new Follower("Kenan"));
        channel.notify("Hello");
    }
}
