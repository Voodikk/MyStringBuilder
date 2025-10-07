package org.voodikk.geometry;



public class Main {
    public static void main(String[] args) {
        MyStringBuilder msb = new MyStringBuilder("Йоу ");

        msb.append("Мабой ");
        System.out.println(msb);

        msb.append("Тебя че щелкнуть?");
        System.out.println(msb);

        msb.undo();
        System.out.println(msb);

        msb.undo();
        System.out.println(msb);
    }
}