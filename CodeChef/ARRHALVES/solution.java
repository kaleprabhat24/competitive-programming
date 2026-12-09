        
        while (T-- > 0) {
            int N = Integer.parseInt(br.readLine().trim());
            st = new StringTokenizer(br.readLine());
            
            long sumA = 0; // Sum of indices of elements > N in the first half
            long sumB = 0; // Sum of indices of elements <= N in the second half
            
            for (int i = 1; i <= 2 * N; i++) {
                int val = Integer.parseInt(st.nextToken());
                
                if (i <= N && val > N) {
                    sumA += i;
                } else if (i > N && val <= N) {
                    sumB += i;
                }
            }
            
            out.append(sumB - sumA).append("\n");
        }
        
        System.out.print(out);
    }
}
