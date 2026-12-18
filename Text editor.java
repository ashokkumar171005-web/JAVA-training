
import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        int pos = s.lastIndexOf(" ");

        if (pos != -1) {
            s = s.substring(0, pos);
        }

        System.out.println(s);

        sc.close();
    }
}
