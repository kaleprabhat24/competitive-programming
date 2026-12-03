            // Sort the array in ascending order
            Arrays.sort(A);
            
            long operations = 0;
            boolean possible = true;
            
            for (int i = 0; i < N; i++) {
                int target = i + 1; // 1-based target value
                if (A[i] > target) {
                    possible = false;
                    break;
                }
                operations += (target - A[i]);
            }
            
            if (possible) {
                System.out.println(operations);
            } else {
                System.out.println(-1);
            }
        }
        sc.close();
    }
}
