public class Motorcycle{
    String name;
    int cc;
    public static void main(String[] args) {
        Motorcycle mc1 = new Motorcycle();
        mc1.name="KTM";
        mc1.cc=500;

        Motorcycle mc2 = new Motorcycle();
        mc2.name="FZ";
        mc2.cc=600;

        System.out.println(mc1.name);
        System.out.println(mc2.name);
    }
}