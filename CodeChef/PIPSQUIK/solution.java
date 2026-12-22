import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int T = sc.nextInt();
            
            while (T-- > 0) {
                int N = sc.nextInt();
                int H = sc.nextInt();
                int Y1 = sc.nextInt();
                int Y2 = sc.nextInt();
                int L = sc.nextInt();
                
                int passedBarriers = 0;
                
                for (int i = 0; i < N; i++) {
                    int type = sc.nextInt();
                    int X = sc.nextInt();
                    
                    // Only attempt to cross if Edward hasn't already collapsed
                    if (L > 0) {