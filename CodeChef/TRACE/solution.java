                    currentTrace += A[r][c];
                    r++;
                    c++;
                }
                maxTrace = Math.max(maxTrace, currentTrace);
            }
            
            // Diagonals starting from the first column (rows 1 to N-1, column 0)
            for (int row = 1; row < N; row++) {
                int r = row, c = 0;
                int currentTrace = 0;
                while (r < N && c < N) {
                    currentTrace += A[r][c];
                    r++;
                    c++;
                }
                maxTrace = Math.max(maxTrace, currentTrace);
            }
            
            System.out.println(maxTrace);
        }
        sc.close();
    }
}
