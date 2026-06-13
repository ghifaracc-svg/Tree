public class BinaryTreeArrayMain17 {
    public static void main(String[] args) {
        BinaryTreeArray17 bta = new BinaryTreeArray17();

        Student17 m1 = new Student17("244107020138", "Devin", "TI-1I", 3.57);
        Student17 m2 = new Student17("244107020023", "Dewi", "TI-1I", 3.85);
        Student17 m3 = new Student17("244107020225", "Wahyu", "TI-1I", 3.21);
        Student17 m4 = new Student17("244107020076", "Angelina", "TI-1I", 3.54);
        Student17 m5 = new Student17("244107020223", "Andhika", "TI-1I", 3.72);
        Student17 m6 = new Student17("244107020226", "Bima", "TI-1I", 3.37);
        Student17 m7 = new Student17("244107020181", "Eiyu", "TI-1I", 3.46);

        Student17[] data = {m1, m2, m3, m4, m5, m6, m7};

        bta.populateData(data, data.length - 1);

        System.out.println("In-order traversal:");
        bta.traverseInOrder(0);

        System.out.println("\nPre-order traversal:");
        bta.traversePreOrder(0);

        // Testing method add()
        Student17 m8 = new Student17("244107020999", "Rafi", "TI-1I", 3.90);
        bta.add(m8);

        System.out.println("\nAfter adding new student:");
        System.out.println("Pre-order traversal:");
        bta.traversePreOrder(0);
    }
}