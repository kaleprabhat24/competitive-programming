            for (int i = 0; i < n; i++) {
                int a = Integer.parseInt(st.nextToken());
                if ((a & 1) == 0) {
                    evenCount++;
                }
            }
            
            if (evenCount == 0) {
                out.append(0).append("\n");
            } else if ((x & 1) == 1) {
                // X is odd: 1 operation fixes 2 even numbers
                out.append((evenCount + 1) / 2).append("\n");
            } else {
                // X is even: need at least 1 odd number to fix 1 even number per operation
                if (evenCount == n) {
                    out.append(-1).append("\n");
                } else {
                    out.append(evenCount).append("\n");
                }
            }
        }
        System.out.print(out);
    }
}
