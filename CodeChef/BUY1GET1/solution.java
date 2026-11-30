        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int t = sc.nextInt();
        
        while (t-- > 0) {
            String s = sc.next();
            int[] freq = new int[128];
            
            for (int i = 0; i < s.length(); i++) {
                freq[s.charAt(i)]++;
            }
            
            int cost = 0;
            for (int count : freq) {
                cost += (count + 1) / 2;
            }
            
            System.out.println(cost);
        }
        sc.close();
    }
}
