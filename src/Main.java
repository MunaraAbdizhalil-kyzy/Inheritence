//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
BMW bmw = new BMW("M5",2020,250,5);
    System.out.println("Model: " + bmw.getModel());
    System.out.println("Year: " + bmw.getYear());
    System.out.println("Speed: " + bmw.getSpeed());
    System.out.println("Value: " + bmw.getValue());
    bmw.drive();

    KIA kia =new KIA("Kia sport",2022,true,5);
    System.out.println("Model: " + kia.getModel());
    System.out.println("Year: " + kia.getYear());
    System.out.println("Automat: " + kia.isAutomat());
    System.out.println("Place: " + kia.getPlace());
    kia.drive();
}
