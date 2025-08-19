package creational;

import java.io.Serializable;

public class Prototype  {
}
interface Document extends Cloneable, Serializable {
    Document clone();
    void print();
    void print(String text);
}
class Printer implements Document, Serializable {
    public String context;
    public void print(String text){
        this.context = text;
    }
    public Printer(String context) {
        this.context = context;
    }

    @Override
    public Document clone() {
        try {
            return (Document) super.clone();
        }
        catch (CloneNotSupportedException e) {
            return null;
        }
    }

    public void print(){
        System.out.println(this.context);
    }

    public static void main(String[] args) {
        Printer printer = new Printer("printer orginal");
        Printer printerClone = (Printer) printer.clone();
        printerClone.print("printer clone");
        printer.print();
        printerClone.print();
    }

}
