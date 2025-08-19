package structual;

public class Facade {
}
class Cpu{
    public void cpu(){
        System.out.println("cpu start");
    }
}
class Memory {
    public void load(){
        System.out.println("load start");
    }
}
class ComputerFacade{
    Cpu cpu=new Cpu();
    Memory memory=new Memory();
    public void computerStart(){
        cpu.cpu();
        memory.load();
        System.out.println("computer start");
    }
}