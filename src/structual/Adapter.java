package structual;

public class Adapter {
}
interface play{
    void play(String file);
}
class m4 implements play{
    public void play(String file){
        System.out.println(file);
    }
}
class m3{
    public void play(String file){
        System.out.println(file);
    }
}
class m3adapter implements play{
    private final m3 m3;

    m3adapter(m3 m3) {
        this.m3 = m3;
    }

    public void play(String file){
        m3.play(file);
    }
}