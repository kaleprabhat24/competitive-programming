                    if (A[i] > A[i + 1]) {
                        int temp = A[i];
                        A[i] = A[i + 1];
                        A[i + 1] = temp;
                    }
                } else {
                    if (A[i] < A[i + 1]) {
                        int temp = A[i];
                        A[i] = A[i + 1];
                        A[i + 1] = temp;
                    }
                }
            }
            
            for (int i = 0; i < N; i++) {
                sb.append(A[i]);
                if (i < N - 1) sb.append(" ");
            }
            sb.append("\n");
        }
        
        System.out.print(sb.toString());
    }
}
