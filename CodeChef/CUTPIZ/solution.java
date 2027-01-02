                for (int i = 0; i < n; i++) {
                    a[i] = sc.nextInt();
                }
                
                Arrays.sort(a);
                
                // Start GCD with the wrap-around gap between the last and first cut
                int g = 360 - a[n - 1] + a[0];
                
                // Compute GCD across all consecutive angular gaps
                for (int i = 0; i < n - 1; i++) {
                    int gap = a[i + 1] - a[i];
                    g = gcd(g, gap);
                }
                
                // Total equal slices required is 360 / g. Subtract existing n cuts.
                int additionalCuts = (360 / g) - n;
                System.out.println(additionalCuts);
            }
        }
        sc.close();
    }
}
