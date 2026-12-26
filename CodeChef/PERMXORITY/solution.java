        
        while (t-- > 0) {
            int n = sc.nextInt();
            
            if (n == 2) {
                out.append("-1\n");
            } else if (n % 2 == 1) {
                for (int i = 1; i <= n; i++) {
                    out.append(i).append(i == n ? "" : " ");
                }
                out.append("\n");
            } else {
                out.append("2 3 1 4");
                for (int i = 5; i <= n; i++) {
                    out.append(" ").append(i);
                }
                out.append("\n");
            }
        }
        
        System.out.print(out.toString());
        sc.close();
    }
}
