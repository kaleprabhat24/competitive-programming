            
            // Using 1-based indexing for positions
            for (int i = 1; i <= n; i++) {
                long val = Math.abs(Long.parseLong(st.nextToken()));
                
                if (i % 2 == 1) {
                    initialSum += val;
                    minOdd = Math.min(minOdd, val);
                } else {
                    initialSum -= val;
                    maxEven = Math.max(maxEven, val);
                }
            }
            
            if (maxEven > minOdd) {
                initialSum += 2 * (maxEven - minOdd);
            }
            
            out.append(initialSum).append("\n");
        }
        
        System.out.print(out);
    }
}
