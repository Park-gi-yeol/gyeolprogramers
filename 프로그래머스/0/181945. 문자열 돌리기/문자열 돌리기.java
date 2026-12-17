import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a = sc.next();

        String[] result = a.split("");
        for(String c : result) {
            System.out.println(c);
        }
    }
}