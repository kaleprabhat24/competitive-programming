            
            // Difference array to track guest changes at each timestamp
            int[] timeline = new int[1002];
            for (int i = 0; i < N; i++) {
                timeline[arrival[i]]++;
                timeline[departure[i]]--;
            }
            
            int currentGuests = 0;
            int maxGuests = 0;
            
            // Sweep through time 1 to 1000 to find the peak
            for (int t = 1; t <= 1000; t++) {
                currentGuests += timeline[t];
                if (currentGuests > maxGuests) {
                    maxGuests = currentGuests;
                }
            }
            
            System.out.println(maxGuests);
        }
        sc.close();
    }
}
