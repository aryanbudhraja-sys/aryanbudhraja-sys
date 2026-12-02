public class LinearProbingHashTable {

    static final int TABLE_SIZE = 17; // larger than both the 13-slot hash range and the 15 keys to insert
    Integer[] table = new Integer[TABLE_SIZE];

    static int hash(int key) {
        return key % 13;
    }

    void insert(int key) {
        int index = hash(key);
        int probes = 0;
        while (table[index] != null) {
            index = (index + 1) % TABLE_SIZE;
            probes++;
            if (probes == TABLE_SIZE) throw new RuntimeException("Hash table is full");
        }
        table[index] = key;
    }

    void print() {
        for (int i = 0; i < TABLE_SIZE; i++) {
            System.out.println(i + ": " + (table[i] == null ? "-" : table[i]));
        }
    }

    public static void main(String[] args) {
        int[] keys = {1, 5, 21, 26, 39, 14, 15, 16, 17, 18, 19, 20, 111, 145, 146};
        LinearProbingHashTable ht = new LinearProbingHashTable();
        for (int k : keys) ht.insert(k);
        ht.print();
    }
}
