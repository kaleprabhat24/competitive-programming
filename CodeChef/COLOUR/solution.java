            int y = Integer.parseInt(st.nextToken());
            int z = Integer.parseInt(st.nextToken());

            int ans = 0;
            // Bit 0: Red+Green, Bit 1: Red+Blue, Bit 2: Green+Blue
            for (int mask = 0; mask < 8; mask++) {
                int needX = 0, needY = 0, needZ = 0;
                if ((mask & 1) != 0) { needX++; needY++; }
                if ((mask & 2) != 0) { needX++; needZ++; }
                if ((mask & 4) != 0) { needY++; needZ++; }

                if (needX <= x && needY <= y && needZ <= z) {
                    int secondary = Integer.bitCount(mask);
                    int primaryLeft = (needX < x ? 1 : 0)
                                    + (needY < y ? 1 : 0)
                                    + (needZ < z ? 1 : 0);
                    ans = Math.max(ans, secondary + primaryLeft);
                }
            }
            sb.append(ans).append('\n');
        }
        System.out.print(sb.toString());
    }
}
