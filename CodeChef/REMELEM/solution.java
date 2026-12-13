        while (T-- > 0) {
            st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            long K = Long.parseLong(st.nextToken());
            
            st = new StringTokenizer(br.readLine());
            long minVal = Long.MAX_VALUE;
            long maxVal = Long.MIN_VALUE;
            
            for (int i = 0; i < N; i++) {
                long val = Long.parseLong(st.nextToken());
                if (val < minVal) minVal = val;
                if (val > maxVal) maxVal = val;
            }
            
            if (N == 1 || minVal + maxVal <= K) {
                out.append("YES\n");
            } else {
                out.append("NO\n");
            }
        }
        System.out.print(out.toString());
    }
}
