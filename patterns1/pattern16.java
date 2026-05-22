public class pattern16 {
    public static void main(String[] args) {
        int n = 4;
        for (int i = 0; i <= 4; i++) {
            for (char j = 'A'; j <= 'A' + (n - i - 1); j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
