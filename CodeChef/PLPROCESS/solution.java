                }
                
                // Case where Processor 1 gets 0 tasks and Processor 2 gets all tasks
                long minTime = totalSum;
                long prefixSum = 0;
                
                // Test all prefix splits from 1 to N tasks on Processor 1
                for (int i = 0; i < n; i++) {
                    prefixSum += a[i];
                    long suffixSum = totalSum - prefixSum;
                    long currentMax = Math.max(prefixSum, suffixSum);
                    
                    if (currentMax < minTime) {
                        minTime = currentMax;
                    }
                }
                
                System.out.println(minTime);
            }
        }
        sc.close();
    }
}
