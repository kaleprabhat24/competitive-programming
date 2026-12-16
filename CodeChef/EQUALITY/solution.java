        while (T-- > 0) {
            int N = Integer.parseInt(br.readLine().trim());
            long[] a = new long[N];
            long sumA = 0;
            
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < N; i++) {
                a[i] = Long.parseLong(st.nextToken());
                sumA += a[i];
            }
            
            long totalX = sumA / (N - 1);
            
            for (int i = 0; i < N; i++) {
                long xi = totalX - a[i];
                out.append(xi).append(i == N - 1 ? "" : " ");
            }
            out.append("\n");
        }
        
        System.out.print(out.toString());
    }
}
