import java.util.Scanner;

public class sheet_4_x {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        char[][] arr = new char[n][m];

        for (int i = 0; i < n; i++) {
            String s=sc.next();
            for (int j = 0; j<m; j++) {
                arr[i][j] =s.charAt(j);
            }
        }

        int x = sc.nextInt();
        int y = sc.nextInt();

        x--;
        y--;

        boolean ans = true;

        for (int i = x - 1; i <= x + 1; i++) {
            for (int j = y - 1; j <= y + 1; j++) {

                if (i >= 0 && i < n && j >= 0 && j < m) {

                    if (i == x && j == y) {
                        continue;
                    }

                    if (arr[i][j] != 'x') {
                        ans = false;
                    }
                }
            }
        }

        if (ans) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }

        sc.close();
    }
}