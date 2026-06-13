public class BinaryTreeArray17 {
    Student17[] data;
    int idxLast;

    public BinaryTreeArray17() {
        data = new Student17[10];
        idxLast = -1;
    }

    void populateData(Student17[] data, int idxLast) {
        this.data = data;
        this.idxLast = idxLast;
    }

    // Method add()
    void add(Student17 student) {
        if (idxLast < data.length - 1) {
            idxLast++;
            data[idxLast] = student;
        } else {
            System.out.println("Array is full!");
        }
    }

    // In-Order Traversal
    void traverseInOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (data[idxStart] != null) {
                traverseInOrder(2 * idxStart + 1);
                data[idxStart].print();
                traverseInOrder(2 * idxStart + 2);
            }
        }
    }

    // Pre-Order Traversal
    void traversePreOrder(int idxStart) {
        if (idxStart <= idxLast) {
            if (data[idxStart] != null) {
                data[idxStart].print();
                traversePreOrder(2 * idxStart + 1);
                traversePreOrder(2 * idxStart + 2);
            }
        }
    }
}