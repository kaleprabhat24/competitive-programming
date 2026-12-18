            int t = sc.nextInt();
            
            while (t-- > 0) {
                int n = sc.nextInt();
                int x = sc.nextInt();
                
                // Add symmetric pairs (x - i) and (x + i)
                for (int i = 1; i <= n / 2; i++) {
                    out.append(x - i).append(" ").append(x + i).append(" ");
                }
                
                // If N is odd, add x itself
                if (n % 2 != 0) {
                    out.append(x);
                }
                
                out.append("\n");
            }
        }
        
        System.out.print(out.toString());
        sc.close();
    }
}
