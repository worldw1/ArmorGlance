package dev.worldw1.armorglance;

public class LogicTest {
    public static void main(String[] args) {
        assert Durability.percent(1,10)==10;
        assert Durability.percent(-1,50)==0;
        assert Durability.percent(20,0)==100;
        assert Durability.color(10,10,30)==0xffff6868;
        assert Durability.color(30,10,30)==0xffffc05a;
        assert Durability.color(31,10,30)==0xff70e8bf;
    }
}
