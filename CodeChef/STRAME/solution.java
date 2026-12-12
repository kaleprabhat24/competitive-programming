            }
            String s = st.nextToken();

            int zeros = 0;
            int ones = 0;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '0') {
                    zeros++;
                } else {
                    ones++;
                }
            }

            int moves = Math.min(zeros, ones);
            if (moves % 2 == 1) {
                out.append("Zlatan\n");
            } else {
                out.append("Ramos\n");
            }
        }

        System.out.print(out.toString());
    }
}
