public class Student17 {
    String nim, name, className;
    double ipk;

    public Student17() {
    }

    public Student17(String nm, String nama, String kls, double ip) {
        nim = nm;
        name = nama;
        className = kls;
        ipk = ip;
    }

    void print() {
        System.out.println(nim + " - " + name + " - " + className + " - " + ipk);
    }
}