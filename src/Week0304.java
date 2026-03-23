public class Week0304 {

    static class Client {
        String name;
        int riskScore;
        double accountBalance;

        Client(String name, int riskScore, double accountBalance) {
            this.name = name;
            this.riskScore = riskScore;
            this.accountBalance = accountBalance;
        }

        public String shortName() {
            return name.substring(name.length() - 1); // A, B, C
        }

        public String toString() {
            return name + ":" + riskScore;
        }
    }

    // 🔵 Bubble Sort (Ascending)
    public static int bubbleSort(Client[] arr) {
        int swaps = 0;

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                }
            }
        }
        return swaps;
    }

    // 🟢 Insertion Sort (Descending)
    public static void insertionSort(Client[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].riskScore < key.riskScore) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {

        Client[] clients = {
                new Client("clientC", 80, 5000),
                new Client("clientA", 20, 2000),
                new Client("clientB", 50, 3000)
        };

        // 🔹 Input
        System.out.print("Input: [");
        for (int i = 0; i < clients.length; i++) {
            System.out.print(clients[i]);
            if (i != clients.length - 1) System.out.print(", ");
        }
        System.out.println("]");

        // 🔹 Bubble Sort
        Client[] bubbleArr = clients.clone();
        int swaps = bubbleSort(bubbleArr);

        System.out.print("Bubble (asc): [");
        for (int i = 0; i < bubbleArr.length; i++) {
            Client c = bubbleArr[i];
            System.out.print(c.shortName() + ":" + c.riskScore);
            if (i != bubbleArr.length - 1) System.out.print(", ");
        }
        System.out.println("] // Swaps: " + swaps);

        // 🔹 Insertion Sort
        Client[] insertionArr = clients.clone();
        insertionSort(insertionArr);

        System.out.print("Insertion (desc): [");
        for (int i = 0; i < insertionArr.length; i++) {
            Client c = insertionArr[i];
            System.out.print(c.shortName() + ":" + c.riskScore);
            if (i != insertionArr.length - 1) System.out.print(", ");
        }
        System.out.println("]");

        // 🔹 Top 3 Risks
        System.out.print("Top 3 risks: ");
        for (int i = 0; i < insertionArr.length; i++) {
            Client c = insertionArr[i];
            System.out.print(c.shortName() + "(" + c.riskScore + ")");
            if (i != insertionArr.length - 1) System.out.print(", ");
        }
        System.out.println();
    }
}