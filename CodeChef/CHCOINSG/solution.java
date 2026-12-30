import java.io.*;

class Codechef {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int t = sc.nextInt();
            StringBuilder out = new StringBuilder();
            
            while (t-- > 0) {
                long n = sc.nextLong();
                
                if (n % 6 == 0) {
                    out.append("Misha\n");
                } else {
                    out.append("Chef\n");
                }
            }
            System.out.print(out);
        }
        sc.close();
    }
}
