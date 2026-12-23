                continue;
            }
            
            out.append("YES\n");
            
            // Construct Array A: [1 ... n/4] and [3n/4 + 1 ... n]
            for (int i = 1; i <= n / 4; i++) {
                out.append(i).append(" ");
            }
            for (int i = (3 * n) / 4 + 1; i <= n; i++) {
                out.append(i).append(" ");
            }
            out.append("\n");
            
            // Construct Array B: [n/4 + 1 ... 3n/4]
            for (int i = n / 4 + 1; i <= (3 * n) / 4; i++) {
                out.append(i).append(" ");
            }
            out.append("\n");
        }
        
        System.out.print(out.toString());
    }
}
