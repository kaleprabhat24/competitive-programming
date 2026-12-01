class Codechef {
    public static void main (String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        
        int n = sc.nextInt();
        int currentLen = 0;
        int maxLen = 0;
        
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            if (val != 0) {
                currentLen++;
                if (currentLen > maxLen) {
                    maxLen = currentLen;
                }
            } else {
                currentLen = 0;
            }
        }
        
        System.out.println(maxLen);
    }
}
