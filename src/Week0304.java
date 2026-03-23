import java.util.*;

class Transaction {
    String id;
    double fee;
    String timestamp; // HH:MM

    Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class Week0304 {

    // Bubble Sort (by fee)
    public static int[] bubbleSortByFee(List<Transaction> list) {
        int n = list.size();
        boolean swapped;
        int passes = 0, swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            passes++;

            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                }
            }

            if (!swapped) break;
        }

        return new int[]{passes, swaps};
    }

    // Insertion Sort (fee + timestamp)
    public static void insertionSort(List<Transaction> list) {
        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            while (j >= 0 && compare(list.get(j), key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    // Comparator
    private static int compare(Transaction t1, Transaction t2) {
        if (t1.fee != t2.fee) {
            return Double.compare(t1.fee, t2.fee);
        }
        return t1.timestamp.compareTo(t2.timestamp);
    }

    // Outliers
    public static List<Transaction> findOutliers(List<Transaction> list) {
        List<Transaction> outliers = new ArrayList<>();
        for (Transaction t : list) {
            if (t.fee > 50) {
                outliers.add(t);
            }
        }
        return outliers;
    }

    public static void main(String[] args) {

        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));

        // 🔹 Input print
        System.out.println("Input transactions:");
        for (Transaction t : transactions) {
            System.out.println(t.id + ", fee=" + t.fee + ", ts=" + t.timestamp);
        }

        // 🔹 Bubble Sort copy
        List<Transaction> bubbleList = new ArrayList<>(transactions);
        int[] stats = bubbleSortByFee(bubbleList);

        System.out.print("BubbleSort (fees): [");
        for (int i = 0; i < bubbleList.size(); i++) {
            Transaction t = bubbleList.get(i);
            System.out.print(t.id + ":" + t.fee);
            if (i != bubbleList.size() - 1) System.out.print(", ");
        }
        System.out.println("] // " + stats[0] + " passes, " + stats[1] + " swaps");

        // 🔹 Insertion Sort copy
        List<Transaction> insertionList = new ArrayList<>(transactions);
        insertionSort(insertionList);

        System.out.print("InsertionSort (fee+ts): [");
        for (int i = 0; i < insertionList.size(); i++) {
            System.out.print(insertionList.get(i));
            if (i != insertionList.size() - 1) System.out.print(", ");
        }
        System.out.println("]");

        // 🔹 Outliers
        List<Transaction> outliers = findOutliers(insertionList);

        if (outliers.isEmpty()) {
            System.out.println("High-fee outliers: none");
        } else {
            System.out.println("High-fee outliers: " + outliers);
        }
    }
}