package org.Machine;
import org.junit.jupiter.api.Test;

class ImmutableMachine {
    private final int id;
    private final Screen screen;

    public ImmutableMachine(int id, Screen screen){
        this.id = id;
        this.screen = screen.clone();
    }

    public int getId() {
        return id;
    }

    public Screen getScreen(){
        return screen.clone();
    }
}

class Screen implements Cloneable {
    private final int id;
    private String msg;

    public Screen(int id, String msg){
        this.id = id;
        this.msg = msg;
    }

    public int getId() {
        return id;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    @Override
    public Screen clone() {
        try {
            return (Screen) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}

class ImmutableMachineTest {
    // Тестируем иммутабельность класса ImmutableMachine
    @Test
    public void TestScreenImmutability() {
        ImmutableMachine machine = new ImmutableMachine(0,
                new Screen(1, "This is the original"));

        Screen screenCopy = machine.getScreen();
        screenCopy.setMsg("This is a copy");

        // Проверяем, что изменение копии не меняет изначальное значение
        assert(!screenCopy.getMsg().equals(machine.getScreen().getMsg()));
    }
}