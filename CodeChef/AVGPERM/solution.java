    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            
            if (n == 3) {
                out.append("3 2 1\n");
            } else {
                out.append(n).append(" ").append(n - 2).append(" ");
                for (int i = 1; i <= n - 4; i++) {
                    out.append(i).append(" ");
                }
                out.append(n - 3).append(" ").append(n - 1).append("\n");
            }
        }
        
        System.out.print(out.toString());
    }
}
