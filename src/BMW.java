public class BMW extends Car{
    private int speed;
    private int value;

    public BMW(String model, int year, int speed, int value) {
        super(model, year);
        this.speed = speed;
        this.value = value;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }


}
