        String line = br.readLine();
        if (line == null) return;
        int T = Integer.parseInt(line.trim());
        
        while (T-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long D = Long.parseLong(st.nextToken());
            long d = Long.parseLong(st.nextToken());
            long P = Long.parseLong(st.nextToken());
            long Q = Long.parseLong(st.nextToken());
            
            long n = D / d; // Number of complete intervals
            long r = D % d; // Remaining days
            
            // Sum for complete intervals + sum for remaining days
            long completeIntervalsSum = d * (n * P + Q * (n * (n - 1) / 2));
            long remainingDaysSum = r * (P + n * Q);
            
            out.append(completeIntervalsSum + remainingDaysSum).append("\n");
        }
        
        System.out.print(out);
    }
}
