
import java.util.Scanner;
import java.util.Arrays;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine().toLowerCase().replace(" ", "");
        String s2 = sc.nextLine().toLowerCase().replace(" ", "");

        char a[] = s1.toCharArray();
        char b[] = s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) {
            System.out.println("Both sentences are Anagrams");
        } else {
            System.out.println("Both sentences are Not Anagrams");
        }

        sc.close();
    }
}
