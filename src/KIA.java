public class KIA extends Car {
    private boolean automat;
    private int place;

    public KIA(String model, int year, boolean automat, int place) {
        super(model, year);
        this.automat = automat;
        this.place = place;
    }

    public boolean isAutomat() {
        return automat;
    }

    public void setAutomat(boolean automat) {
        this.automat = automat;
    }

    public int getPlace() {
        return place;
    }

    public void setPlace(int place) {
        this.place = place;
    }


}
