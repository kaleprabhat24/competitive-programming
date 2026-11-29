import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int base = ((n - 1) / 8) * 8;
            int rem = n % 8;
            
            switch (rem) {
                case 1:
                    System.out.println((base + 4) + "LB");
                    break;
                case 2:
                    System.out.println((base + 5) + "MB");
                    break;
                case 3:
                    System.out.println((base + 6) + "UB");
                    break;
                case 4: