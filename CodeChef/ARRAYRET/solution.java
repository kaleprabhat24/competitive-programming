        
        while (T-- > 0) {
            int N = Integer.parseInt(br.readLine().trim());
            StringTokenizer st = new StringTokenizer(br.readLine());
            
            long[] B = new long[N];
            long sumB = 0;
            
            for (int i = 0; i < N; i++) {
                B[i] = Long.parseLong(st.nextToken());
                sumB += B[i];
            }
            
            long sumA = sumB / (N + 1);
            
            for (int i = 0; i < N; i++) {
                out.append(B[i] - sumA).append(" ");
            }
            out.append("\n");
        }
        
        System.out.print(out.toString());
    }
}
