        
        if (sc.hasNextInt()) {
            int t = sc.nextInt();
            StringBuilder out = new StringBuilder();
            
            while (t-- > 0) {
                long n = sc.nextLong();
                long k = sc.nextLong();
                
                long totalPairs = (n * (n - 1)) / 2;
                
                if (k >= n / 2) {
                    out.append(totalPairs).append("\n");
                } else {
                    long untouched = n - 2 * k;
                    long missingPairs = (untouched * (untouched - 1)) / 2;
                    out.append(totalPairs - missingPairs).append("\n");
                }
            }
            System.out.print(out);
        }
        sc.close();
    }
}
